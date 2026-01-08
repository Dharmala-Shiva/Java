class Balance
{
    int bal;
     synchronized void setBalance()
    {
        int i;
        for(i=0;i<5;i++)
        {
            bal=bal+1;
            System.out.println("Amount = "+bal);
        try{
            Thread.sleep(3000);
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
       }
    }
}
class parent extends Thread{
    Balance b;
    parent(Balance b)
    {
        this.b=b;
    }
    public void run()
    {
        b.setBalance();
        System.out.println(Thread.currentThread().getName());
    }
}
class Child extends Thread
{
   Balance b;

Child(Balance b)
   {
    this.b=b;
   }
   public void run()
   {
    b.setBalance();
    System.out.println(Thread.currentThread().getName());
   }
}
public class synchronization {
    public static void main(String a[])
    {
        Balance b=new Balance();
        parent p=new parent(b);
        Child c=new Child(b);
        p.start();
        c.start();
    }
}
