class developer extends employee{
    void code()
    {
        System.out.println("work on code");
    }
}
public class develop {

    public static void main(String[] args) {
       developer d=new developer();
       d.work();
       d.code();
    }
}
