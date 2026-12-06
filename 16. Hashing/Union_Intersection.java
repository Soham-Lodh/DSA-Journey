import java.util.*;
public class Union_Intersection {
    static int union(int a1[],int a2[]){
        HashSet<Integer> hs=new HashSet<>();
        for(int i:a1)hs.add(i);
        for(int i:a2)hs.add(i);
        for(int i:hs)System.out.print(i+"\t");
        System.out.println();
        return hs.size();
    }
    static int intersection(int a1[],int a2[]){
        HashSet<Integer> hs=new HashSet<>();
        for(int i:a1)hs.add(i);
        int c=0;
        for(int i:a2){
            if(hs.contains(i)){
                c++;
                hs.remove(i);
                System.out.print(i+"\t");
            }
        }
        System.out.println();
        return c;
    }
    public static void main(String args[]){
        int a1[]={1,2,3,4,5};
        int a2[]={4,5,6,7,8};
        System.out.println("Union: "+union(a1,a2));
        System.out.println("Intersection: "+intersection(a1,a2));
    }
}
