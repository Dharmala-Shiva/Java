import java.util.*;
class skipCount{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
        Stack<Integer> st=new Stack<>();
        int skipCount=0;
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && st.peek()<a[i]){
                st.pop();
                skipCount++;
            }
            st.push(a[i]);
        }
        System.out.println(skipCount);
    }
}