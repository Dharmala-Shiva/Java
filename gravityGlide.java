import java.util.*;
class gravityGlide{
    static class Point{
        int x,y;
        Point(int a,int b)
        {
            x=a;
            y=b;
        }
        public int hashCode(){
            return(x<<32)^y;
        }
        public boolean equals(Object o){
            if(this==o)
                return true;
            if(!(o instanceof Point))
                return false;
            Point p=(Point)o;
            return x==p.x && y==p.y;
        }
    }
    static class PathNode{
        int x,y,id;
        PathNode(int a,int b,int c){
            x=a;
            y=b;
            id=c;
        }
        public int hashCode(){
            int h=x;
            h=(h<<21)^y;
            h=(h<<21)^id;
            return h;
        }
        public boolean equals(Object o){
            if(this==o)
                return true;
            if(!(o instanceof PathNode))
                return false;
            PathNode p=(PathNode)o;
            return x==p.x && y==p.y && id==p.id;
        }
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        List<Integer>in=new ArrayList<>();
        while(sc.hasNextInt())
            in.add(sc.nextInt());
        if(in.isEmpty())
            return;
        int i=0,n=in.get(i++),q;
        List<int[]>lines=new ArrayList<>();
        for(int j=0;j<n;j++){
            lines.add(new int[]{in.get(i),in.get(i+1),in.get(i+2),in.get(i+3)});
            i+=4;
        }
        int sx=in.get(i++),sy=in.get(i++);q=in.get(i++);
        Map<Point,List<Integer>>mapA=new HashMap<>();
        Map<PathNode,int[]>mapB=new HashMap<>();
        for(int j=0;j<lines.size();j++){
            int[]a=lines.get(j);
            int x1=a[0],y1=a[1],x2=a[2],y2=a[3];
            int dx=x2>x1?1:-1,dy=y2>y1?1:-1,len=Math.abs(x2-x1);
            if(dy==-1){
                for(int k=0;k<len;k++){
                    int x=x1+dx*k,y=y1-k;
                    mapA.computeIfAbsent(new Point(x,y),v->new ArrayList<>()).add(j);
                    mapB.put(new PathNode(x,y,j),new int[]{x+dx,y-1});
                }
                mapA.computeIfAbsent(new Point(x2,y2),v->new ArrayList<>()).add(j);
            }
            else{
                for(int k=0;k<len;k++){
                    int x=x2-dx*k,y=y2-k;
                    mapA.computeIfAbsent(new Point(x,y),v->new ArrayList<>()).add(j);
                    mapB.put(new PathNode(x,y,j),new int[]{x-dx,y-1});
                }
                mapA.computeIfAbsent(new Point(x1,y1),v->new ArrayList<>()).add(j);
            }
        }
        java.util.function.BiFunction<Integer,Integer,int[]>nextPos=(cx,cy)->{
            for(int ny=cy-1;ny>=0;ny--)
                if(mapA.containsKey(new Point(cx,ny)))
                    return new int[]{cx,ny};
            return new int[]{cx,0};
        };
        int cx=sx,cy=sy;
        if(!mapA.containsKey(new Point(cx,cy))){
            int[]t=nextPos.apply(cx,cy);
            cx=t[0];cy=t[1];
        }
        while(true){
            if(cy==0)
                break;
            if(!mapA.containsKey(new Point(cx,cy))){
                int[]t=nextPos.apply(cx,cy);
                cx=t[0];cy=t[1];
                continue;
            }
            List<Integer>ids=mapA.get(new Point(cx,cy));
            if(ids.size()==1){
                int si=ids.get(0);
                PathNode key=new PathNode(cx,cy,si);
                if(!mapB.containsKey(key)){
                    int[]t=nextPos.apply(cx,cy);
                    cx=t[0];cy=t[1];
                    continue;
                }
                if(q==0)
                    break;
                q--;
                int[]nt=mapB.get(key);
                cx=nt[0];cy=nt[1];
            }
            else{
                long val=(long)cx*cy;
                List<int[]>opts=new ArrayList<>();
                for(int si:ids){
                    PathNode key=new PathNode(cx,cy,si);
                    if(mapB.containsKey(key))opts.add(mapB.get(key));
                }
                if(q<=val){
                    if(opts.isEmpty()){
                        int[]t=nextPos.apply(cx,cy);
                        cx=t[0];cy=t[1];
                        continue;
                    }
                    break;
                }
                q-=val;
                if(opts.isEmpty()){
                    int[]t=nextPos.apply(cx,cy);
                    cx=t[0];cy=t[1];
                    continue;
                }
                int bx=0,by=-1;
                for(int[]p:opts){
                    if(p[1]>by){
                        by=p[1];
                        bx=p[0];
                    }
                }
                if(q==0)
                    break;
                q--;
                cx=bx;cy=by;
            }
        }
        System.out.print(cx+" "+cy);
    }
}
