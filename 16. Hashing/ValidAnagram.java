import java.util.*;
public class ValidAnagram {
    static boolean valid(String s,String t){
        if(s.length()!=t.length())return false;
        HashMap<Character,Integer> hm=new HashMap<>();
        for(char ch:s.toCharArray()){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        for(char ch:t.toCharArray()){
            if(hm.containsKey(ch)){
                if(hm.get(ch)>0)hm.put(ch,hm.get(ch)-1);
                else return false;
            }
            else return false;
        }
        return true;
    }
    public static void main(String args[]){
        String s="race",t="case";
        System.out.println(valid(s,t));
    }
}