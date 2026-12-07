import java.util.*;
public class SumSum0 {
    static int maxLength(int arr[]) {
        // code here
        HashMap<Integer,Integer> hm=new HashMap<>();
        int sum=0;
        int len=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum==0)len=Math.max(len,i+1);
            if(hm.containsKey(sum)){
                len=Math.max(len,(i-hm.get(sum)));
            }
            else hm.put(sum,i);
        }
        return len;
    }
    public static void main(String args[]){
        int arr[]={1,2,-3,3,1};
        System.out.println(maxLength(arr));
    }
}
