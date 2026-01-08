import java.util.*;
public class matrix {
    public static void main(String args[])
    {
        int p,q,m,n,i,j,k;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of matrix-1");
        m=sc.nextInt();
        n=sc.nextInt();
        System.out.println("enter size of matrix-2");
        p=sc.nextInt();
        q=sc.nextInt();
        int a[][]=new int [m][n];
        int b[][]=new int [p][q];
        int c[][]=new int [m][q];
        System.out.println("enter Matrix-1");
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            a[i][j]=sc.nextInt();
        }
        System.out.println("enter Matrix-2");
        for(i=0;i<p;i++)
        {
            for(j=0;j<q;j++)
            b[i][j]=sc.nextInt();
        }
        for (i=0;i<m;i++)
        {
            for(j=0;j<q;j++)
            {
                c[i][j]=0;
                for(k=0;k<p;k++)
                c[i][j]+=a[i][k]+b[k][j];
            }
        }
        System.out.println("Product of Matrix is");
        for(i=0;i<m;i++)
        {
            for(j=0;j<q;j++)
            System.out.print(c[i][j]+" ");
            System.out.println();
        }
    }
    
}
