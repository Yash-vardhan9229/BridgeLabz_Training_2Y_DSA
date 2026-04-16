import java.util.Stack;

public class SafeStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        if(!st.isEmpty()){
            st.pop();
        } else {
            System.out.println("Underflow");
        }
    }
}