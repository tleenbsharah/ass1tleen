
public class EmailJobTemplate extends AbstractJobTemplate {
    public EmailJobTemplate(String name, String config, String templateBody) {
        super("EMAIL", name, config, templateBody);
    }

    @Override
    protected JobTemplatePrototype copy() {
        return new EmailJobTemplate(name, config, templateBody);
    }
}
