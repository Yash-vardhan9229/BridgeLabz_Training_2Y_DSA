class Movie{
    String name;
    Movie prev,next;
    Movie(String n){ name=n; }
}
public class Q2_MovieDLL{
    static Movie head,tail;
    static void add(String n){
        Movie m=new Movie(n);
        if(head==null){ head=tail=m; }
        else{ tail.next=m; m.prev=tail; tail=m; }
    }
    static void display(){
        Movie t=head;
        while(t!=null){ System.out.println(t.name); t=t.next;}
    }
    public static void main(String[] a){
        add("X"); add("Y"); display();
    }
}