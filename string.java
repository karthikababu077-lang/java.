public class string {
    public static void main(String[] args)
    {
        String str="hello java ";
        System.out.println("length= "+str.length());
        System.out.println("Character at index 2:"+str.charAt(2));
        System.out.println("Substring(2,7)="+str.substring(2,7));
        String str2="hello java world";
        System.out.println("str equals to str2="+str.trim().equals(str2));
        System.out.println("contains 'java'="+str.contains("java"));
        System.out.println("index of 'j'="+str.indexOf("j"));
        System.out.println("after replace="+str.replace("java","python"));
        System.out.println(str.toUpperCase());
        System.out.println("'"+str.trim()+"'");
    }
}
