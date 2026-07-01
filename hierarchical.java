class shape
{
    void draw()
    {
        System.out.println("Drawing shape");
    }
}
class circle extends shape{
    void area()
    {
        System.out.println("circle area");
    }
}
class square extends shape{
    void area()
    {
        System.out.println("square area");
    }
}
public class hierarchical {
    public static void main(String[] args) {
        circle s=new circle();
        s.draw();
        s.area();
        square c=new square();
        c.draw();
        c.area();

    }
}
