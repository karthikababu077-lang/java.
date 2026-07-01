class A 
{
    void display()
    {
        System.out.println("from A");
    }
}
class B extends A
{
    void display()
    {
        System.out.print("from B");
    }
}
class C extends A{
    void display()
    {
        System.out.print("from c");
    }
}
class D extends B,C 
{

}
public class Multipleinheritance {
    public static void main(String[] args) {
        D obj=new D();
        obj.display();
    }
}
