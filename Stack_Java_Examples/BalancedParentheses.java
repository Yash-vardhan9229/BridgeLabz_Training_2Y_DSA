import java.util.Stack;

public class BalancedParentheses {
    public static void main(String[] args) {
        String s = "(){}";
        Stack<Character> st = new Stack<>();
        for(char c: s.toCharArray()){
            if(c=='('||c=='{'||c=='[') st.push(c);
            else if(!st.isEmpty()) st.pop();
        }
        System.out.println(st.isEmpty() ? "Balanced" : "Not Balanced");
    }
}