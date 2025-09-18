import java.util.Set;
import java.util.HashSet;

public class User {
    private String userId;
    private String name;
    private Set<Permission> permissions;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.permissions = new HashSet<>();
    }

    public String getUserId() {
        return userId;
    }
    public String getName() {
        return name;
    }
    public Set<Permission> getPermissions() {
        return permissions;
    }

    public void grantPermission(Permission perm) {
        permissions.add(perm);
    }

    public void revokePermission(Permission perm) {
        permissions.remove(perm);
    }

    public boolean hasPermission(Permission perm) {
        return permissions.contains(perm);
    }
}
