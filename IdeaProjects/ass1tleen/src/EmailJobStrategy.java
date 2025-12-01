
public class EmailJobStrategy implements JobStrategy {
    @Override
    public void execute(Job job, Connection connection) {
        System.out.println("[EmailJobStrategy] Preparing to send email using config: " + job.getConfig());
        connection.executeQuery("INSERT INTO email_sent (job, status) VALUES ('" + job.getId() + "', 'SENT')");
    }
}