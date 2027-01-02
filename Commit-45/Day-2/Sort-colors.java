class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length-1;
        int l=0,h=n,it=0;

        while(it<=h){
            if(nums[it]==0){
                int temp=nums[l];
                nums[l]=nums[it];
                nums[it]=temp;
                it++;
                l++;
            }else if(nums[it]==2){
                int temp=nums[h];
                nums[h]=nums[it];
                nums[it]=temp;
                h--;
            }else{
                it++;
            }
        }
    }
}
