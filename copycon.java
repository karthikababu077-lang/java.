class student{
    String name;
    int age;
    student(String n,int a)
    {
        name =n;
        age=a;
    }
    student(student s)
    {
        name=s.name;
        age=s.age;
    }
    void display()
    {
        System.out.println("name:"+name);
        System.out.println("age:"+age);
    }
}
public class copycon {
    public static void main(String[] args) {
        student s1=new student("karthi",19);
        student s2=new student(s1);
        s1.display();
        s2.display();
    }
}
