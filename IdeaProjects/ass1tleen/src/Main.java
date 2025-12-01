
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TMPS Refactored App ===");

        // 1) Build ConnectionPool with max 10 connections
        ConnectionPool pool = new ConnectionPool(10);

        // 2) Build JobStrategyFactory
        JobStrategyFactory strategyFactory = new JobStrategyFactory();

        // 3) Real executor and proxy wrapper
        RealJobExecutor realExecutor = new RealJobExecutor(strategyFactory);
        ProxyJobExecutor proxyExecutor = new ProxyJobExecutor(realExecutor, pool);

        // 4) Build prototypes once and register
        JobTemplateRegistry registry = new JobTemplateRegistry();
        registry.register("MonthlyReport", TemplateBuilder.buildReportTemplate("MonthlyReport", "format=PDF;brand=TaskMaster"));
        registry.register("MonthlyEmail", TemplateBuilder.buildEmailTemplate("MonthlyEmail", "format=HTML;all=true"));
        registry.register("ETLJob", TemplateBuilder.buildDataTemplate("ETLJob", "batchSize=500"));

        // create users
        User alice = new User("alice", Arrays.asList("EMAIL", "REPORT"));
        User bob = new User("bob", Arrays.asList("DATA"));

        System.out.println("\n--- Create Report Job from prototype (fast clone) ---");
        Job reportJob = registry.getClone("MonthlyReport").createJobInstance();
        reportJob.setRequestedBy(alice);

        System.out.println("\n--- Execute job via Proxy (permissions checked) ---");
        proxyExecutor.executeJob(reportJob);

        System.out.println("\n--- Create Email Job from prototype (fast clone) ---");
        Job emailJob = registry.getClone("MonthlyEmail").createJobInstance();
        emailJob.setRequestedBy(alice);

        proxyExecutor.executeJob(emailJob);

        System.out.println("\n--- Create Data Job from prototype (fast clone) but user lacks permission ---");
        Job dataJob = registry.getClone("ETLJob").createJobInstance();
        dataJob.setRequestedBy(alice); // alice has no DATA permission -> will be denied
        proxyExecutor.executeJob(dataJob);

        System.out.println("\n--- Data Job by Bob (has permission) ---");
        Job dataJob2 = registry.getClone("ETLJob").createJobInstance();
        dataJob2.setRequestedBy(bob);
        proxyExecutor.executeJob(dataJob2);
    }
}
