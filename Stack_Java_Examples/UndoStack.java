import java.util.Stack;

public class UndoStack {
    public static void main(String[] args) {
        Stack<String> st = new Stack<>();
        st.push("A");
        st.push("B");
        st.pop(); // undo
        System.out.println(st.peek());
    }
}