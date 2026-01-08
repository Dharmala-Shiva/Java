import java.io.*;
import java.util.*;

public class solveTheExpression {
    static List<String> splitBlocks(List<String> lines, int width) {
        int mx = 0;
        for(String s:lines) mx=Math.max(mx,s.length());
        List<String> padded=new ArrayList<>();
        for(String s:lines)padded.add(s+" ".repeat(mx-s.length()));
        int count=(mx+(width-3))/width;
        List<String> result=new ArrayList<>();
        for(int g=0;g<count;g++){
            int start=g*width;
            StringBuilder grp=new StringBuilder();
            for(int r=0;r<3;r++){
                String row=padded.get(r);
                if(start+3>row.length())row=row+" ".repeat(start+3-row.length());
                grp.append(row, start, start+3);
            }
            result.add(grp.toString());
        }
        return result;
    }

    static int nonBlankCount(List<String> data){
        int cnt=0;
        for(String s:data){
            for(char c:s.toCharArray())if(c!=' '){cnt++;break;}
        }
        return cnt;
    }

    static List<String> chooseBest(List<String> src,int expected){
        List<String> p4=splitBlocks(src,4);
        List<String> p3=splitBlocks(src,3);
        if(expected>0){
            if(p4.size()==expected)return p4;
            if(p3.size()==expected)return p3;
        }
        return nonBlankCount(p4)>=nonBlankCount(p3)?p4:p3;
    }

    static String makeMask(String s){
        StringBuilder b=new StringBuilder();
        for(char c:s.toCharArray())b.append(c==' '?"0":"1");
        return b.toString();
    }

    static Map<String,String> buildTable(List<String> src,List<String> symbols){
        List<String> chunks=chooseBest(src,symbols.size());
        Map<String,String> tbl=new HashMap<>();
        for(int i=0;i<Math.min(chunks.size(),symbols.size());i++){
            tbl.put(makeMask(chunks.get(i)),symbols.get(i));
        }
        return tbl;
    }

    static List<String> decodeExpr(List<String> src,Map<String,String> lookup){
        List<String> parts=chooseBest(src,-1);
        List<String> tokens=new ArrayList<>();
        StringBuilder num=new StringBuilder();
        for(String g:parts){
            String bits=makeMask(g);
            if(lookup.containsKey(bits)){
                String val=lookup.get(bits);
                if(val.chars().allMatch(Character::isDigit)){
                    num.append(val);
                }else{
                    if(num.length()>0){tokens.add(num.toString());num.setLength(0);}
                    tokens.add(val);
                }
            }else if(bits.contains("1")){
                if(num.length()>0){tokens.add(num.toString());num.setLength(0);}
            }
        }
        if(num.length()>0)tokens.add(num.toString());
        return tokens;
    }

    static String orBits(String a,String b){
        int w=Math.max(a.length(),b.length());
        a="0".repeat(w-a.length())+a;
        b="0".repeat(w-b.length())+b;
        StringBuilder r=new StringBuilder();
        for(int i=0;i<w;i++)r.append((a.charAt(i)=='1'||b.charAt(i)=='1')?'1':'0');
        return r.toString();
    }

    static String andBits(String a,String b){
        int w=Math.max(a.length(),b.length());
        a="0".repeat(w-a.length())+a;
        b="0".repeat(w-b.length())+b;
        StringBuilder r=new StringBuilder();
        for(int i=0;i<w;i++)r.append((a.charAt(i)=='1'&&b.charAt(i)=='1')?'1':'0');
        return r.toString();
    }

    static String notBits(String a){
        StringBuilder r=new StringBuilder();
        for(char c:a.toCharArray())r.append(c=='1'?'0':'1');
        return r.toString();
    }

    static String numToBits(String n,Map<String,String> digitMap){
        StringBuilder sb=new StringBuilder();
        for(char c:n.toCharArray())sb.append(digitMap.getOrDefault(String.valueOf(c),"000000000"));
        return sb.toString();
    }

    static String bitsToNum(String bits,Map<String,String> map){
        if(bits.isEmpty())return "0";
        int pad=bits.length()%9;
        if(pad>0)bits="0".repeat(9-pad)+bits;
        StringBuilder res=new StringBuilder();
        for(int i=0;i<bits.length();i+=9){
            String seg=bits.substring(i,i+9);
            res.append(map.getOrDefault(seg,"0"));
        }
        String s=res.toString().replaceFirst("^0+","");
        return s.isEmpty()?"0":s;
    }

    static String evalExpr(List<String> toks,Map<String,String> bitMap){
        Deque<String> vals=new ArrayDeque<>();
        Deque<String> ops=new ArrayDeque<>();
        Map<String,Integer> pr=new HashMap<>();
        pr.put("~",3);pr.put("|",2);pr.put("&",1);
        Runnable exec=()->{
            if(ops.isEmpty())return;
            String op=ops.pop();
            if(op.equals("~")){
                String a=vals.isEmpty()?"000000000":vals.pop();
                vals.push(notBits(a));
            }else{
                String b=vals.isEmpty()?"000000000":vals.pop();
                String a=vals.isEmpty()?"000000000":vals.pop();
                vals.push(op.equals("|")?orBits(a,b):andBits(a,b));
            }
        };
        for(String t:toks){
            if(t.equals("(")){ops.push(t);}
            else if(t.equals(")")){
                while(!ops.isEmpty()&&!ops.peek().equals("("))exec.run();
                if(!ops.isEmpty()&&ops.peek().equals("("))ops.pop();
            }else if(pr.containsKey(t)){
                while(!ops.isEmpty()&&!ops.peek().equals("(")&&pr.get(ops.peek())>=pr.get(t))exec.run();
                ops.push(t);
            }else vals.push(numToBits(t,bitMap));
        }
        while(!ops.isEmpty())exec.run();
        return vals.isEmpty()?"":vals.pop();
    }

    public static void main(String[] args)throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        List<String> lines=new ArrayList<>();
        for(int i=0;i<9;i++)lines.add(br.readLine());
        List<String> top=lines.subList(0,3);
        List<String> mid=lines.subList(3,6);
        List<String> bot=lines.subList(6,9);
        List<String> digits=Arrays.asList("0","1","2","3","4","5","6","7","8","9");
        List<String> ops=Arrays.asList("|","&","~","(",")");
        Map<String,String> digTable=buildTable(top,digits);
        Map<String,String> opTable=buildTable(mid,ops);
        Map<String,String> revDigit=new HashMap<>();
        for(var e:digTable.entrySet())revDigit.put(e.getValue(),e.getKey());
        Map<String,String> bitToDig=new HashMap<>(digTable);
        Map<String,String> fullTable=new HashMap<>();
        fullTable.putAll(digTable);
        fullTable.putAll(opTable);
        List<String> expr=decodeExpr(bot,fullTable);
        String evalBits=evalExpr(expr,revDigit);
        String result=bitsToNum(evalBits,bitToDig);
        System.out.print(result);
    }
}
