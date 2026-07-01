class student
{
    String name;
    int age;
    student()
    {
        name="unknown";
        age=0;
    }
    student(String n ,int a)
    {
        name =n;
        age =a;
    }
    void display()
    {
        System.out.println("name"+name);
        System.out.println("age"+age);
        System.out.println("----------");
    }
}
public class conoverload {
    public static void main(String[] args) {
        student s1=new student();
        student s2=new student("john",19);
        student s3=new student("karthi",19);
        s1.display();
        s2.display();
        s3.display();
    }
}
