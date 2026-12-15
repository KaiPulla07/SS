 import java.util.*;

public class RBAC {
    static Map<String, Set<String>> roles = Map.of(
        "ADMIN", Set.of("read", "write", "delete"),
        "USER", Set.of("read"));

    static boolean rbac(String role, String action) {
        return roles.getOrDefault(role, Set.of()).contains(action);
    }

    static boolean abac(String dept, int hour, String fileDept) {
        return dept.equals(fileDept) && hour >= 9 && hour < 18;
    }

    public static void main(String[] args) {
        System.out.println("RBAC ADMIN delete : " + rbac("ADMIN", "delete"));
        System.out.println("RBAC USER  delete : " + rbac("USER", "delete"));
        System.out.println("ABAC HR, 10h, HR file : " + abac("HR", 10, "HR"));
        System.out.println("ABAC IT, 10h, HR file : " + abac("IT", 10, "HR"));
        System.out.println("ABAC HR, 22h, HR file : " + abac("HR", 22, "HR"));
    }
}
