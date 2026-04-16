class User{
    int id;
    User next;
    User(int i){ id=i;}
}
public class Q7_SocialSLL{
    static User head;
    static void add(int i){
        User u=new User(i);
        u.next=head; head=u;
    }
    static void display(){
        User t=head;
        while(t!=null){ System.out.println(t.id); t=t.next;}
    }
    public static void main(String[] a){
        add(1); add(2); display();
    }
}