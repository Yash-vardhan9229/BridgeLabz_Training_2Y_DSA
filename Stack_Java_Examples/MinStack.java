import java.util.Stack;

public class MinStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> min = new Stack<>();

        int[] arr = {5,3,7};
        for(int x: arr){
            st.push(x);
            if(min.isEmpty() || x<=min.peek()) min.push(x);
        }
        System.out.println("Min: "+min.peek());
    }
}