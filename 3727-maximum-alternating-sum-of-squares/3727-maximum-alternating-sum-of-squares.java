class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n=nums.length;
        long[] s=new long[n];
        for(int i=0;i<n;i++){
            s[i]=nums[i]*nums[i];
        }
        Arrays.sort(s);
        int odd=n/2;
        long ans=0;
        for(int i=0;i<odd;i++){
            ans-=s[i];
        }
        for(int i=odd;i<n;i++){
            ans+=s[i];
        }
        return ans;
    }
}