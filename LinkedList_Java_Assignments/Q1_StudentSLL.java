class Student {
    int roll;
    String name;
    Student next;
    Student(int r, String n){ roll=r; name=n; }
}
public class Q1_StudentSLL {
    static Student head;
    static void add(int r,String n){
        Student s=new Student(r,n);
        s.next=head; head=s;
    }
    static void display(){
        Student t=head;
        while(t!=null){ System.out.println(t.roll+" "+t.name); t=t.next;}
    }
    public static void main(String[] a){
        add(1,"A"); add(2,"B"); display();
    }
}