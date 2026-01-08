class FThread extends Thread
{
   public void run()
   {
    int i;
    for(i=1;i<=10;i++)
    {
        System.out.println("value of i =" +i);
        try
        {
            Thread.sleep(5000);
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
    }
   }
}
class SThread extends Thread
{
   public void run()
   {
    int j;
    for(j=10;j>1;j--)
    {
        System.out.println("value of j =" +j);
        try
        {
            Thread.sleep(5000);
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
    }
   }
}
public class Thdemo
{
    public static void main(String a[])
    {
        FThread f=new FThread();
        SThread s=new SThread();
        f.start();
        s.start();
    }
}