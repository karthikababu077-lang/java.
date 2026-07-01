interface camera
{
    void clickphoto();
}
interface musicplayer
{
    void playmusic();
}
class smartphone implements camera,musicplayer
{
    public void clickphoto()
    {
        System.out.println("to clickphoto");
    }
    public void playmusic()
    {
        System.out.println("to play music");
    }
}
public class multiinterfaceeg {
    public static void main(String[] args) {
        smartphone s=new smartphone();
        s.clickphoto();
        s.playmusic();
    }
}
