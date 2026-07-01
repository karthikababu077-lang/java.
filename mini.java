public class mini {
    public static void main(String[] args)
    {
        int[] c={10,20,5,40,15};
        int min=c[0];
        for(int i=1;i<c.length;i++)
        {
            if(c[i]<min)
            {
                min=c[i];
            }
        }
        System.out.print(min);
    }
}
