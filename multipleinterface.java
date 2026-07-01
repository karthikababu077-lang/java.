interface dad
{
    void study();
}
interface mother
{
    void cleaning();
}
class daughter implements dad, mother{
    public void study()
    {
        System.out.println("i am study");
    }
    public void cleaning()
    {
        System.out.println("i am cleaned");
    }
}
public class multipleinterface {
    public static void main(String[] args) {
        daughter d=new daughter();
        d.study();
        d.cleaning();
    }
}
