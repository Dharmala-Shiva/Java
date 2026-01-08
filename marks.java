import java.util.*;
class marks
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 4 Subject marks");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int avg=(a+b+c+d)/4;
        if(avg>80)
        System.out.println("Outstanding");
        else if(avg>70 && avg<80)
        System.out.println("Good");
        else if(avg>60 && avg<50)
        System.out.println("Average");
        else if(avg>35 && avg<50)
        System.out.println("Pass");
        else
        System.out.println("Fail");
    }
}
