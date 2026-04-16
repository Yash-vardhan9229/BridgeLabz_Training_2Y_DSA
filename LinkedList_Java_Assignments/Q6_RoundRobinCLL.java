class Process{
    int id,bt;
    Process next;
    Process(int i,int b){ id=i; bt=b;}
}
public class Q6_RoundRobinCLL{
    static Process head;
    static void add(int i,int b){
        Process p=new Process(i,b);
        if(head==null){ head=p; p.next=head;}
        else{
            Process t=head;
            while(t.next!=head) t=t.next;
            t.next=p; p.next=head;
        }
    }
    public static void main(String[] a){
        add(1,5); add(2,3);
        System.out.println("Added");
    }
}