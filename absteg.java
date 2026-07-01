abstract class bank
{
    abstract void getintrestrate();
    void bankinfo()
    {
        System.out.println("banking");
    }
}
class SBI extends bank
{
    void getintrestrate()
    {
        System.out.println("7.8");
    }
}
class ICICI extends bank
{
    void getintrestrate()
    {
        System.out.println("6.5");
    }
}
public class absteg {
    public static void main(String[] args) {
       ICICI i=new ICICI();
       i.getintrestrate();
       SBI s=new SBI();
       s.getintrestrate();
       i.bankinfo();

    }
}
