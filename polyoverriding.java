class notification
{
    void send(){
        System.out.println("sound produced");
    }
}
class email extends notification{
    void send()
    {
        System.out.println("email send notification");
    }
}
class SMS extends notification
{
    void send()
    {
        System.out.println("SMS send notification");
    }
}
class whatsapp extends notification{
    void send()
    {
        System.out.println("whatsapp send notification");
    }
}
public class polyoverriding {
    public static void main(String[] args) {
        notification n=new email();
        notification n2=new SMS();
        notification n3=new whatsapp();
        n.send();
        n2.send();
        n3.send();
    }
}
