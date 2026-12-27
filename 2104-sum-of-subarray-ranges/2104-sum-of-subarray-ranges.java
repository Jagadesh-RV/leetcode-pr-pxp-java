class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        for(int i=0;i<nums.length;i++){
            int minval=nums[i];
            int maxval=nums[i];
            for(int j=i;j<nums.length;j++){
                minval=Math.min(minval,nums[j]);
                maxval=Math.max(maxval,nums[j]);
                ans+=(maxval-minval);
            }
        }
    
    return ans;
    }
}