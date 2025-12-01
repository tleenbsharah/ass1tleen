
public interface JobStrategy {
    void execute(Job job, Connection connection);
}