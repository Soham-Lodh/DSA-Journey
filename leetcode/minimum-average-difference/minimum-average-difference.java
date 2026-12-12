class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sub[]=new long[n];
        long pre[]=new long[n];
        pre[0]=nums[0];
        sub[n-1]=nums[n-1];
        for(int i=1;i<n;i++)pre[i]=pre[i-1]+nums[i];
        for(int i=n-2;i>=0;i--)sub[i]=sub[i+1]+nums[i];
        long min=Integer.MAX_VALUE;
        int index=0;
        for(int i=0;i<nums.length;i++){
            long preSum=pre[i]/(i+1);
            long subSum=(i==n-1)?0:sub[i+1]/(n-i-1);
            long res=Math.abs(preSum-subSum);
            if(res<min){
                min=res;
                index=i;
            }
        }
        return index;
    }
}