class student
{
    String name;
    int age;
    student(String n,int a)
    {
        name=n;
        age=a;
    }
    void display()
    {
        System.out.println("name:"+name);
        System.out.println("age:"+age);
    }
}
public class paracon {
    public static void main(String[] args) {
        student s1=new student("karthi",19);
        s1.display();
    }
}
