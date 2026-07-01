class student{
    String name;
    int age;
    student()
    {
        name="unknown";
        age=0;
    }
    void display()
    {
        System.out.println("name:"+name);
        System.out.println("age:"+age);
    }
}
public class defaultcon {
    public static void main(String[] args) {
        student s1=new student();
        s1.display();
    }
}
