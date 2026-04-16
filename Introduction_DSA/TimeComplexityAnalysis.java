import java.util.HashSet;

public class Problem2 {
    public static void main(String[] args) {
        HashSet<String> users = new HashSet<>();
        users.add("john");
        users.add("alice");
        users.add("bob");

        String target = "alice";

        if (users.contains(target)) {
            System.out.println("Username exists");
        } else {
            System.out.println("Username not found");
        }
    }
}