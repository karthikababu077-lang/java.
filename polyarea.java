class shapes
{
    int area(int a)
    {
        return a*a;
    }
    int area(int a,int b)
    {
        return a*b;
    }
    double area(double a)
    {
        return 3.14*a*a;
    }
}
public class polyarea {
    public static void main(String[] args) {
        shapes a=new shapes();
        System.out.println("area of square:"+a.area(5));
        System.out.println("area of rectangle:"+a.area(5,4));
        System.out.println("area of circle:"+a.area(10));
    }
}
