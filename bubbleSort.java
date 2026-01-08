// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class bubbleSort {
    public static void main(String[] args) {
        int a[]={5,4,3,2,1};
        bubble(a,a.length-1,0);//(array,row,col);
        for(int i=0;i<a.length;i++)
            System.out.print(a[i]+" ");
        System.out.println();
        selection(a,a.length-1,0,0);//(array,row,col,maxIndex);
        for(int i=0;i<a.length;i++)
            System.out.print(a[i]+" ");
    }
    public static void bubble(int a[],int r,int c){
        if(r==0)
            return ;
        if(c<r){
            if(a[c]>a[c+1]){
                int t=a[c];
                a[c]=a[c+1];
                a[c+1]=t;
            }
            bubble(a,r,c+1);
        }
        else
            bubble(a,r-1,0);
    }
    public static void selection(int a[],int r,int c,int max){
        if(r==0)
            return ;
        if(c<r){
            if(a[c]>a[max])
                selection(a,r,c+1,c);
            else
                selection(a,r,c+1,max);
        }
        else{
            int t=a[max];
            a[max]=a[r-1];
            a[r-1]=t;
            selection(a,r-1,0,0);
        }
    }
}