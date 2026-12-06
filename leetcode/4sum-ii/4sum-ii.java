class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer,Integer> hs=new HashMap<>();
        int n=nums1.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int k=nums1[i]+nums2[j];
                hs.put(k,hs.getOrDefault(k,0)+1);
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int k=nums3[i]+nums4[j];
                k*=(-1);
                count+=hs.getOrDefault(k,0);
            }
        }
        return count;
    }
}