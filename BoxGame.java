import java.util.*;
class BoxGame {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt())
            return;
        int rows=sc.nextInt(),cols=sc.nextInt();
        sc.nextLine();
        int[]count=new int[cols];
        for(int i=0;i<rows;i++){
            String line=sc.nextLine().replace(" ","");
            for(int j=0;j<cols;j++)
                if(line.charAt(j)=='*')
                    count[j]++;
        }
        int moves=sc.nextInt();
        sc.nextLine();
        for(int t=0;t<moves;t++){
            String dir=sc.nextLine().trim();
            int[]freq=new int[rows+1];
            for(int v:count)
                freq[v]++;
            int[]suf=new int[rows+2];
            int run=0;
            for(int x=rows;x>=0;x--){
                run+=freq[x];
                suf[x]=run;
            }
            int[]next=new int[rows];
            if(dir.equals("right")){
                for(int j=0;j<rows;j++)next[j]=suf[j+1];
            }
            else{
                for(int j=0;j<rows;j++)next[j]=suf[rows-j];
            }
            count=next;
        }

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                char c=(i>=rows-count[j])?'*':'.';
                if(j>0)
                    System.out.print(" ");
                System.out.print(c);
            }
            if(i+1<rows)
                System.out.println();
        }
    }
}
