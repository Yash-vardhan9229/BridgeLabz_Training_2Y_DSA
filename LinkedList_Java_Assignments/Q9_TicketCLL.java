class Ticket{
    int id;
    Ticket next;
    Ticket(int i){ id=i;}
}
public class Q9_TicketCLL{
    static Ticket head;
    static void add(int i){
        Ticket t=new Ticket(i);
        if(head==null){ head=t; t.next=head;}
        else{
            Ticket temp=head;
            while(temp.next!=head) temp=temp.next;
            temp.next=t; t.next=head;
        }
    }
    public static void main(String[] a){
        add(1); add(2);
        System.out.println("Done");
    }
}