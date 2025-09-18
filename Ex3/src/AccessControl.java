public class AccessControl {
    // Kiểm tra user có quyền trên document hay không
    public static void checkPermission(User user, Permission perm) throws SecurityException {
        if (!user.hasPermission(perm)) {
            throw new SecurityException("User " + user.getName() + " does not have permission: " + perm);
        }
    }
}