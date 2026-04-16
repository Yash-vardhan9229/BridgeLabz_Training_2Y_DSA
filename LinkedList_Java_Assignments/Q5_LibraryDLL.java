class Book{
    int id;
    Book prev,next;
    Book(int i){ id=i;}
}
public class Q5_LibraryDLL{
    static Book head,tail;
    static void add(int i){
        Book b=new Book(i);
        if(head==null) head=tail=b;
        else{ tail.next=b; b.prev=tail; tail=b;}
    }
    static void display(){
        Book t=head;
        while(t!=null){ System.out.println(t.id); t=t.next;}
    }
    public static void main(String[] a){
        add(1); add(2); display();
    }
}