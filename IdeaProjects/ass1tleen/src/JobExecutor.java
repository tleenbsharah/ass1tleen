public interface JobExecutor {
    void executeJob(Job job);
    // also allow internal direct invocation with provided connection (no permission check)
    void executeJobWithConnection(Job job, Connection connection);
}
