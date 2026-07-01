interface animal
{
    void sound();
}
class dog implements animal{
    public void sound()
    {
        System.out.print("dog barks");
    }
}
public class singleinterface {
    public static void main(String[] args)
    {
        dog d=new dog();
        d.sound();
    }
}
