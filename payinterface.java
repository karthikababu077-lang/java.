interface payment{
    void pay();
}
class UPI implements payment{
    public void pay()
    {
        System.out.println("UPI payment");
    }
}
class card implements payment
{
    public void pay()
    {
        System.out.println("pay done");
    }
}
class cash implements payment
{
    public void pay()
    {
        System.out.println("cash pay");
    }
}
public class payinterface {
    public static void main(String[] args) {
        cash c=new cash();
        c.pay();
        card c1=new card();
        c1.pay();
        UPI c2=new UPI();
        c2.pay();
    }
}
