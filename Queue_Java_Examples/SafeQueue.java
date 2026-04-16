import java.util.LinkedList;
import java.util.Queue;

public class SafeQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        if (!q.isEmpty()) {
            q.poll();
        } else {
            System.out.println("Queue Empty");
        }
    }
}