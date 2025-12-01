
public class RealJobExecutor implements JobExecutor {
    private final JobStrategyFactory strategyFactory;

    public RealJobExecutor(JobStrategyFactory factory) {
        this.strategyFactory = factory;
    }

    @Override
    public void executeJob(Job job) {
        // default: this method must be used in contexts that already have a connection - but we keep compatibility
        System.out.printf("[RealJobExecutor] executeJob called for %s. This method expects a connection via proxy.%n", job.getName());
        throw new UnsupportedOperationException("Use proxy executor or executeJobWithConnection when providing Connection.");
    }

    @Override
    public void executeJobWithConnection(Job job, Connection connection) {
        System.out.printf("[RealJobExecutor] Starting job %s (%s) requested by %s%n",
                job.getName(), job.getType(),
                job.getRequestedBy() == null ? "unknown" : job.getRequestedBy().getName());

        JobStrategy strategy = strategyFactory.getStrategy(job.getType());
        if (strategy == null) {
            System.out.println("Unknown job type - nothing done.");
            return;
        }

        strategy.execute(job, connection);

        System.out.printf("[RealJobExecutor] Finished job %s%n", job.getName());
    }
}
