import java.util.Scanner;

public class Rectangle {
    public float perimeter(int len,int wid)
    {
        return 2*(len+wid);
    }
    public double area(int len,int wid)
    {
        return len*wid;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter length of Rectangle");
        int length=sc.nextInt();
        System.out.println("enter width of Rectangle");
        int width=sc.nextInt();
        Rectangle r=new Rectangle();
        System.out.println("Area="+r.area(length, width));
        System.out.println("Perimeter="+r.perimeter(length, width));
    }
}
