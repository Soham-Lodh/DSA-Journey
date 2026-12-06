import java.util.*;
public class MajorityElement {
	public static void main(String[] args) {
		HashMap<Integer,Integer> hm=new HashMap<>();
		int arr[]= {1,3,2,5,1,3,1,5,1};
		for(int i=0; i<arr.length; i++) {
			hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
		}
		int n=arr.length;
		for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
			if(entry.getValue()>=n/3)System.out.println(entry.getKey());
		}
	}
}
