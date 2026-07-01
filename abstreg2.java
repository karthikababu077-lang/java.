abstract class employee
{
    abstract void  calculatesalary();
    void companyname()
    {
        System.out.println("hopeai");
    }
}
class developer extends employee{
    void calculatesalary()
    {
        System.out.println("1000000");
    }
}
class manager extends employee{
    void calculatesalary()
    {
        System.out.println("2000000");
    }
}
public class abstreg2 {
    public static void main(String[] args) {
        developer d=new developer();
        d.calculatesalary();
        d.companyname();
        manager m=new manager();
        m.calculatesalary();
    }
}
