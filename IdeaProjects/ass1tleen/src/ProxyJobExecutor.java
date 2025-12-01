
public class ProxyJobExecutor implements JobExecutor {
    private final JobExecutor realExecutor;
    private final ConnectionPool pool;

    public ProxyJobExecutor(JobExecutor realExecutor, ConnectionPool pool) {
        this.realExecutor = realExecutor;
        this.pool = pool;
    }

    @Override
    public void executeJob(Job job) {
        User u = job.getRequestedBy();
        String requester = u == null ? "unknown" : u.getName();
        // permission check
        if (u == null || !u.hasPermission(job.getType())) {
            System.out.printf("[Proxy] Permission denied for user %s to run job type %s%n", requester, job.getType());
            return;
        }

        System.out.printf("[Proxy] User %s requested job %s (%s). Validated permissions.%n", requester, job.getName(), job.getType());
        long startTime = System.currentTimeMillis();

        Connection conn = null;
        try {
            conn = pool.acquire();
            System.out.printf("[Proxy] Acquired connection %s for job %s%n", conn.getId(), job.getName());
            // Delegate to real executor (with connection)
            realExecutor.executeJobWithConnection(job, conn);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[Proxy] Interrupted while acquiring connection.");
        } finally {
            if (conn != null) {
                pool.release(conn);
                System.out.printf("[Proxy] Released connection %s for job %s%n", conn.getId(), job.getName());
            }
            long duration = System.currentTimeMillis() - startTime;
            System.out.printf("[Proxy] Job %s finished in %d ms.%n", job.getName(), duration);
        }
    }

    @Override
    public void executeJobWithConnection(Job job, Connection connection) {
        // direct passthrough to real executor (no permission checking) - kept for internal use
        realExecutor.executeJobWithConnection(job, connection);
    }
}
