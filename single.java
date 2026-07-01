class vehicle
{
    void start()
    {
        System.out.print("starting");
    }
}
class car extends vehicle
{
    void drive()
    {
        System.out.print("started driving");
    }
}
public class single{
    public static void main(String[] args) {
        car c=new car();
        c.start();
        c.drive();
    }
}
