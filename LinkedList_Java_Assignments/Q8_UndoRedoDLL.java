class State{
    String text;
    State prev,next;
    State(String t){ text=t;}
}
public class Q8_UndoRedoDLL{
    static State current;
    static void add(String t){
        State s=new State(t);
        if(current!=null){ current.next=s; s.prev=current;}
        current=s;
    }
    static void undo(){
        if(current.prev!=null) current=current.prev;
    }
    public static void main(String[] a){
        add("A"); add("B"); undo();
        System.out.println(current.text);
    }
}