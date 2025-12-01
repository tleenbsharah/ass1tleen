
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class ConnectionPool {
    private final BlockingQueue<Connection> pool;
    private final int MAX_SIZE;
    private final AtomicInteger created = new AtomicInteger(0);

    public ConnectionPool(int maxSize) {
        this.MAX_SIZE = maxSize;
        this.pool = new ArrayBlockingQueue<>(MAX_SIZE);
    }


    public Connection acquire() throws InterruptedException {
        // If there is an available connection, return it immediately
        Connection c = pool.poll();
        if (c != null) return c;


        int cur = created.incrementAndGet();
        if (cur <= MAX_SIZE) {
            String id = "Conn-" + cur;
            System.out.printf("[ConnectionPool] Creating new connection %s%n", id);
            return new SimpleConnection(id);
        } else {

            created.decrementAndGet();
            System.out.println("[ConnectionPool] Max connections reached. Waiting for free connection...");
            return pool.take(); // block until a connection is released
        }
    }


    public void release(Connection c) {
        if (c == null) return;
        if (!pool.offer(c)) {

            System.out.printf("[ConnectionPool] Pool full - discarding connection %s%n", c.getId());
        } else {
            System.out.printf("[ConnectionPool] Released connection %s back to pool.%n", c.getId());
        }
    }
}