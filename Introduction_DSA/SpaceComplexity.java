import java.util.HashSet;

public class Problem3 {
    public static void main(String[] args) {
        int[] completed = {1, 2, 3, 4};
        int[] prereq = {2, 3};

        HashSet<Integer> set = new HashSet<>();
        for (int c : completed) {
            set.add(c);
        }

        boolean allowed = true;
        for (int p : prereq) {
            if (!set.contains(p)) {
                allowed = false;
                break;
            }
        }

        System.out.println(allowed ? "Allowed" : "Not Allowed");
    }
}