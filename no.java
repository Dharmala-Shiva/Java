class NoMoneyException extends Exception{
    public NoMoneyException(String msg)
    {
    super(msg);
    }
}
class no

{
    public static void main(String [] args) throws NoMoneyException
    {
        int bal=1000,wd=2000;
        try{

        
        if(wd > bal)
        {
            throw new NoMoneyException("insufficient fund");
        }
        else{
            System.out.println("success");
        }
    }
    catch(Exception e)
    {
        System.out.println(" outside"+e);
    }
    }
}