
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* Factory maps job type string to strategy instance */
public class JobStrategyFactory {
    private final Map<String, JobStrategy> map = new ConcurrentHashMap<>();

    public JobStrategyFactory() {
        // register default strategies
        register("EMAIL", new EmailJobStrategy());
        register("DATA", new DataProcessingStrategy());
        register("REPORT", new ReportGenerationStrategy());
    }

    public void register(String type, JobStrategy strategy) {
        map.put(type, strategy);
    }

    public JobStrategy getStrategy(String type) {
        return map.get(type);
    }
}
