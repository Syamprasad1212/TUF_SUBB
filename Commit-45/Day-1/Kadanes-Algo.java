class Solution {
    public int maxSubArray(int[] nums) {
        int maxsum=nums[0];
        int sum=0;
        for(int num:nums){
            sum=Math.max(num,sum+num);
            maxsum=Math.max(sum,maxsum);
        }
        
        return maxsum;
    }
}
