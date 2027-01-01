class Solution {
    public int maxProduct(int[] nums) {
        int suf=1,pre=1;
        int res=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(pre==0) pre=1;
            if(suf==0) suf=1;

            pre*=nums[i];
            suf*=nums[nums.length-i-1];
            res=Math.max(res,Math.max(pre,suf));
        }
        return res;
    }
}

/*Negative numbers can turn a small product into a large positive one later, 
 *    so we track both prefix (left-to-right) and suffix (right-to-left) products 
 *    to handle subarrays with an odd number of negatives.
 * 2. Whenever a product hits 0, we reset it to 1 to start fresh for the next subarray.
 * 3. General pattern: For subarray product problems, consider a prefix/suffix product approach.*/
