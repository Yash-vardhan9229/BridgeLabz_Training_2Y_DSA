class Task{
    int id;
    Task next;
    Task(int i){ id=i; }
}
public class Q3_TaskCLL{
    static Task head;
    static void add(int id){
        Task t=new Task(id);
        if(head==null){ head=t; t.next=head;}
        else{
            Task temp=head;
            while(temp.next!=head) temp=temp.next;
            temp.next=t; t.next=head;
        }
    }
    static void display(){
        if(head==null) return;
        Task t=head;
        do{ System.out.println(t.id); t=t.next; }while(t!=head);
    }
    public static void main(String[] a){
        add(1); add(2); display();
    }
}