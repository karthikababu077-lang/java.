import java.util.Scanner;

class animal
{
    String name;
    void showname()
    {
        System.out.println("name:"+name);
    }
}
class dog extends animal{
    void inputdata()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter dog name:");
        name =sc.nextLine();
    }
    void bark()
    {
        System.out.println("barking");
    }
}
public class Scannersingle {
    public static void main(String[] args) {
        dog d=new dog();
        d.inputdata();
        d.bark();
        d.showname();
    }
}
