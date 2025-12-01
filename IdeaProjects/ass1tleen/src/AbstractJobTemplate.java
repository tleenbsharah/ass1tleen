
/* Base abstract implementing common parts */
public abstract class AbstractJobTemplate implements JobTemplatePrototype {
    protected final String type;
    protected final String name;
    protected final String config;
    protected final String templateBody; // simulated heavy content

    protected AbstractJobTemplate(String type, String name, String config, String templateBody) {
        this.type = type;
        this.name = name;
        this.config = config;
        this.templateBody = templateBody;
    }

    @Override
    public Job createJobInstance() {
        // create a light-weight job instance using template data
        String id = name + "-" + System.currentTimeMillis();
        return new Job(id, type, name, config);
    }

    @Override
    public JobTemplatePrototype cloneTemplate() {
        try {
            return (JobTemplatePrototype) super.clone();
        } catch (CloneNotSupportedException e) {
            // fallback: create new instance
            return copy();
        }
    }

    protected abstract JobTemplatePrototype copy();
}
