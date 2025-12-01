

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class JobTemplateRegistry {
    private final Map<String, JobTemplatePrototype> registry = new ConcurrentHashMap<>();

    public void register(String key, JobTemplatePrototype prototype) {
        registry.put(key, prototype);
    }

    public JobTemplatePrototype getClone(String key) {
        JobTemplatePrototype p = registry.get(key);
        return p == null ? null : p.cloneTemplate();
    }
}
