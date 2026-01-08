public class Mdemo 
{
     public static void main()
    {
        System.out.println("Overload");
        
    }
    public static void main(int x)
    {
        System.out.println("Value of x is" +x);
    }
    public static void main(float x,float y)
    {
        System.out.println("Add "+(x+y));
    }
    public static void main(int x,int y)
    {
        System.out.println("MUL="+(x*y));
    }
   public static void main(String []a)
    {
        main();
        main(10);
        main(5.2f,6.4f);
        main(6,7);
    }
}