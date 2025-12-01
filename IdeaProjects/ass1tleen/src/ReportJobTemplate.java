
public class ReportJobTemplate extends AbstractJobTemplate {
    public ReportJobTemplate(String name, String config, String templateBody) {
        super("REPORT", name, config, templateBody);
    }

    @Override
    protected JobTemplatePrototype copy() {
        return new ReportJobTemplate(name, config, templateBody);
    }
}
