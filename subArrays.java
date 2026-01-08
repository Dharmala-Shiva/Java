import java.util.*;
class subArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        a[i]=sc.nextInt();
        int sum=0,max=0;
        for(int i=0;i<n;i++){
          sum+=a[i];
          max=Math.max(max,sum);
          if(sum<0)
          sum=0;
        }
    System.out.print(max);
    }
}
//-2 1 -3 4 -1 2 1 -5 4