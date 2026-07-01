interface pet
{
    void play();
}
interface trainable
{
    void train();
}
class animal
{
    void eat()
    {
        System.out.println("animal is eating");
    }
}
class dog extends animal
{
    void bark()
    {
        System.out.println("dog is barking");
    }
}
class petdog extends dog implements pet,trainable
{
    public void play()
    {
        System.out.println("dog is playing with owner");
    }
    public void train()
    {
        System.out.println("dog is getting trained");
    }
}
public class hybridinterface {
    public static void main(String[] args) {
        petdog p=new petdog();
        p.eat();
        p.bark();
        p.play();
        p.train();
    }
}
