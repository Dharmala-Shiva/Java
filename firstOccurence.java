import java.util.*;
class firstOccurence{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(!map.containsKey(s.charAt(i)))
                map.put(s.charAt(i),i+1);
        }
        String str="";
        for(int i=0;i<s.length();i++){
            int occur=map.get(s.charAt(i));
            str+=String.valueOf(s.charAt(i)).repeat(occur);
            if(i<s.length()-1)
                str+="-";
        }
        System.out.println(str);
    }
}