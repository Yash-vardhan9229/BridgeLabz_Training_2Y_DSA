class Item{
    int id,qty; double price;
    Item next;
    Item(int i,int q,double p){ id=i; qty=q; price=p;}
}
public class Q4_InventorySLL{
    static Item head;
    static void add(int i,int q,double p){
        Item t=new Item(i,q,p);
        t.next=head; head=t;
    }
    static double total(){
        double sum=0;
        Item t=head;
        while(t!=null){ sum+=t.qty*t.price; t=t.next;}
        return sum;
    }
    public static void main(String[] a){
        add(1,2,50); add(2,1,100);
        System.out.println(total());
    }
}