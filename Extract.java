import java.util.*;
class Extract {

    public static String findTank(String a[]){
        int n=a.length;
        int val[]=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            String s=a[i];
            int digit=s.charAt(2)-'0';
            val[i]=digit;
            sum+=digit;
        }

        int leftSum=0;
        for(int i=0;i<n;i++){
            int rightSum=sum-leftSum;
            if(leftSum==rightSum)
                return a[i];
            leftSum+=val[i];
        }
        return "";
    }
    public static void main(String args[]){
        String a[]={"0.4","0.5","0.9"};
        System.out.println(findTank(a));
    }    
}
