class shivaException extends Exception
{
    public shivaException(String msg)
    {
       super(msg);
    }
}
public class exception
{
    public static void main(String []a)
    {
        int i=20;
        int j=0;
        try{
            j=18/i;
            if(j==0)
               throw new shivaException("ShivaException");
            }
        catch(shivaException e)
        {
            j=18/1;
            System.out.println("Default Output");
        }
    }
}