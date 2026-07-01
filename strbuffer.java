public class strbuffer {
    public static void main(String[] args)
    {
        StringBuffer sb=new StringBuffer("Hello");
        System.out.println("append():"+sb.append(" java"));
        System.out.println("insert():"+sb.insert(5," world" ));
        System.out.println("delete():"+sb.delete(5,11));
        System.out.println("replace():"+sb.replace(6,10,"Python"));
        System.out.println("reverse():"+sb.reverse());
        System.out.println("length():"+sb.length());
        System.out.println("charAt(1):"+sb.charAt(1));

    }
}
