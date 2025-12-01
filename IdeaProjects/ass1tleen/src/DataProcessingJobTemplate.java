

public class DataProcessingJobTemplate extends AbstractJobTemplate {
    public DataProcessingJobTemplate(String name, String config, String templateBody) {
        super("DATA", name, config, templateBody);
    }

    @Override
    protected JobTemplatePrototype copy() {
        return new DataProcessingJobTemplate(name, config, templateBody);
    }
}
