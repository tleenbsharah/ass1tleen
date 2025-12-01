public class TemplateBuilder {
    public static JobTemplatePrototype buildEmailTemplate(String name, String config) {
        String body = simulateHeavyLoad("EmailTemplate:" + name);
        return new EmailJobTemplate(name, config, body);
    }

    public static JobTemplatePrototype buildDataTemplate(String name, String config) {
        String body = simulateHeavyLoad("DataTemplate:" + name);
        return new DataProcessingJobTemplate(name, config, body);
    }

    public static JobTemplatePrototype buildReportTemplate(String name, String config) {
        String body = simulateHeavyLoad("ReportTemplate:" + name);
        return new ReportJobTemplate(name, config, body);
    }

    private static String simulateHeavyLoad(String msg) {
        System.out.println("Simulating heavy template creation for: " + msg);
        try { Thread.sleep(1500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        return "Large template body for " + msg;
    }
}
