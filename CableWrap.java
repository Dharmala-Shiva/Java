import java.util.*;

public class CableWrap{
    private static char[][] inputMatrix(Scanner sc){
        int n=sc.nextInt(),m=sc.nextInt();
        sc.nextLine();
        char[][] grid=new char[n][m];
        for(int i=0;i<n;i++){
            String row=sc.nextLine().trim();
            for(int j=0;j<m;j++)
                grid[i][j]=row.charAt(j);
        }
        return grid;
    }

    private static List<int[]> getNeighbour(int r,int c,int n,int m){
        List<int[]> cell=new ArrayList<>();
        if(r>0) 
            cell.add(new int[]{r-1,c});
        if(r<n-1)
            cell.add(new int[]{r+1,c});
        if(c>0) 
            cell.add(new int[]{r,c-1});
        if(c<m-1) 
            cell.add(new int[]{r,c+1});
        return cell;
    }


    private static int[][] findStart(char[][] mat){
        int n=mat.length,m=mat[0].length;
        List<int[]> s=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]!='C') 
                    continue;
                int nearby=0;
                for(int[] nb:getNeighbour(i,j,n,m)){
                    char cell=mat[nb[0]][nb[1]];
                    if(cell=='C'||cell=='R') 
                        nearby++;
                }
                if(nearby==1) 
                    s.add(new int[]{i,j});
            }
        }
        if(s.size()!=2){
            throw new IllegalStateException("Invalid number of cable endpoints");
        }
        return new int[][]{s.get(0),s.get(1)};
    }


    private static int[] findAxis(char[][] mat){
        List<int[]> rods=new ArrayList<>();
        int n=mat.length,m=mat[0].length;
        for(int i=0;i<n;i++)
            for(int j=0;j<m;j++)
                if(mat[i][j]=='R') rods.add(new int[]{i,j});
        if(rods.get(0)[0]==rods.get(1)[0]) return new int[]{rods.get(0)[0],-1};
        return new int[]{-1,rods.get(1)[1]};
    }

    private static boolean isAlligned(int[] rod,int x,int y){
        return rod[0]==x || rod[1]==y;
    }

    private static List<Character> findPath(char[][] mat,int[] src,int[] dest,int[] rod){
        int n=mat.length,m=mat[0].length;
        List<Character> path=new ArrayList<>();
        Set<String> vis=new HashSet<>();

        int[] curr=src.clone();
        while(!(curr[0]==dest[0] && curr[1]==dest[1])){
            int i=curr[0],j=curr[1];
            vis.add(i+","+j);
            boolean moved=false;

            for(int[] nb:getNeighbour(i,j,n,m)){
                int x=nb[0],y=nb[1];
                if(vis.contains(x+","+y)) 
                    continue;
                char cell=mat[x][y];

                if(cell=='C'){
                    if(isAlligned(rod,x,y)) path.add('C');
                    curr=new int[]{x,y};
                    moved=true;
                    break;
                }
                if(cell=='R' && !isAlligned(rod,i,j)){
                    path.add('R');
                    curr=new int[]{x,y};
                    moved=true;
                    break;
                }
            }
            if(!moved) 
                break;
        }
        return path;
    }

    private static List<Character> reduce(List<Character> k){
        if(k.isEmpty()) 
            return k;
        List<Character> s=new ArrayList<>();
        s.add(k.get(0));
        for(int i=1;i<k.size();i++){
            char c=k.get(i);
            if(!s.isEmpty()&&s.get(s.size()-1)==c){
                s.remove(s.size()-1);
            }else{
                s.add(c);
            }
        }
        return s;
    }

    private static int findWraps(List<Character> k,int cost){
        k=reduce(k);
        if(k.isEmpty()||k.size()==1) 
            return cost;
        int minCost=Integer.MAX_VALUE;
        for(int i=0;i<k.size();i++){
            List<Character> temp=new ArrayList<>(k);
            char ch=temp.get(i);
            temp.set(i,ch=='R'?'C':'R');
            minCost=Math.min(minCost,findWraps(temp,cost+1));
        }
        return minCost;
    }

    private static int solve(char[][] mat){
        int[][] srcs=findStart(mat);
        int[] src=srcs[0];
        int[] dest=srcs[1];
        int[] rod=findAxis(mat);
        List<Character> k=findPath(mat,src,dest,rod);
        return findWraps(k,0);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char[][] mat=inputMatrix(sc);
        System.out.print(solve(mat));
    }
}