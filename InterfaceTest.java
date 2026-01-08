interface Car
{
    int Price=1000;
}
public class InterfaceTest implements Car{
    void changePrice()
    {
        int Price=2000;
        System.out.println(Price);
    }    
    public static void main(String args[])
    {
        new InterfaceTest().changePrice();
    }
}
