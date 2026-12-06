import java.util.*;
public class Itenary {
    static void itenary(String[][]plan){
        HashMap<String,String> hm=new HashMap<>();
        HashSet<String> hs=new HashSet<>();
        for(int i=0;i<plan.length;i++){
            hm.put(plan[i][0],plan[i][1]);
            hs.add(plan[i][1]);
        }
        String start="";
        for(String key:hm.keySet()){
            if(!hs.contains(key)){
                start=key;
                break;
            }
        }
        while(hm.containsKey(start)){
            System.out.print(start+"\t");
            start=hm.get(start);
        }
    }
    public static void main(String args[]){
        String[][]points={
            {"MAA","BLR"},
            {"BOM","DEL"},
            {"GOX","MAA"},
            {"DEL","GOX"}
        };
        itenary(points);
    }
}
