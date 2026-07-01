class bankaccount
{
    private double balance;
    public void deposit(double amount)
    {
        if(amount>0)
        {
            balance =balance+amount;
        }
    }
    public void withdraw(double amount)
    {
        if(amount>0 && amount<=balance)
        {
            balance =balance-amount;
        }
        else{
            System.out.print("insufficient balance");
        }
    }
    public double getbalance()
    {
        return balance;
    }
}
public class bank {
    public static void main(String[] args) {
        bankaccount a=new bankaccount();
        a.deposit(5000);
        a.withdraw(2000);
        System.out.println("balance: "+a.getbalance());
    }
    
}
