
import java.util.*;

public class User {
    private final String name;
    private final Set<String> permissions; // use Set for faster checks

    public User(String name, List<String> permissions) {
        this.name = name;
        this.permissions = permissions == null ? new HashSet<>() : new HashSet<>(permissions);
    }

    public String getName() { return name; }
    public boolean hasPermission(String perm) {
        return permissions.contains(perm);
    }
}
