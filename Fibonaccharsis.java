import java.util.*;
class Fibonaccharsis{
    public static void fibonaccharsis() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int ans=0;
        for(int i=0;i<=n;i++){
            int dp[]=new int[k+1];
            dp[k]=n;
            dp[k-1]=i;
            boolean isValid=true;
            for(int j=k-2;j>=1;j--){
                dp[j]=dp[j+2]-dp[j+1];
                if(dp[j]>dp[j+1] || dp[j]<0){
                    isValid=false;
                    break;
                }
            }
            if(isValid)
                ans++;
        }
        System.out.println(ans);
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t!=0){
            fibonaccharsis();
            t--;
        }
    }
}