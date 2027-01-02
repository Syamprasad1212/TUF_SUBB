class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
         Arrays.sort(nums);
        int n=nums.length;
        List<List<Integer>>res=new ArrayList<>();
        for(int i=0;i<n;i++){
            int l=i+1;
            int h=n-1;

            if(i>0 && nums[i]==nums[i-1]) continue;

            while(l<h){
                int sum=nums[i]+nums[l]+nums[h];
                if(sum==0){
                    List<Integer>curr=new ArrayList<>();
                    curr.add(nums[i]);
                    curr.add(nums[l]);
                    curr.add(nums[h]);

                    res.add(curr);
                    while(l<h && nums[l]==nums[l+1])l++;
                    while(l<h && nums[h]==nums[h-1])h--;
                    l++;
                    h--;
                }else if(sum<0){
                    l++;
                }else{
                    h--;
                }
            }
        }
        return res;
    }
}

/*Submitted During TUF Commit-45
Tc:- O(N)
Sc:- O(1)*/
