class Solution {
    static void reverse(int []num,int left,int right){
        while(left<right){
        int temp=num[left];
        num[left]=num[right];
        num[right]=temp;

        left++;
        right--;
    }
    }
    public void nextPermutation(int[] nums) {
        int n=nums.length;

        int piv=-1;

        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                piv=i;
                break;
            }
        }

        if(piv==-1){

            reverse(nums,0,n-1);
            return;
        }

        for(int i=n-1;i>piv;i--){
             if(nums[i] > nums[piv]) {
                int temp = nums[i];
                nums[i] = nums[piv];
                nums[piv] = temp;

                break;
            }
        }
        reverse(nums,piv+1,n-1);
    }
}
