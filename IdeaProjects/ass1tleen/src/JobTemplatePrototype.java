
public interface JobTemplatePrototype extends Cloneable {
    Job createJobInstance(); // returns a Job (fast clone)
    JobTemplatePrototype cloneTemplate();
}
