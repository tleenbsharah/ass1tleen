public class SimpleConnection implements Connection {
    private final String id;

    public SimpleConnection(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void executeQuery(String q) {
        System.out.printf("[Conn %s] Executing query: %s%n", id, q);
    }
}