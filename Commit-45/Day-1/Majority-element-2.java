class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int c1=0,c2=0;
        int e1=0,e2=0;
        for(int num:nums){
            if(c1==0 && e2!=num){
                e1=num;
                c1++;
            }else if(c2==0 && e1!=num){
                e2=num;
                c2++;
            }else if(e1==num){
                c1++;
            }else if(e2==num){
                c2++;
            }else{
                c1--;c2--;
            }
        }
        c1=0;
        c2=0;
        int min=nums.length/3;
        for(int num:nums){
            if(num==e1){
                c1++;
            }else if(num==e2){
                c2++;
            }
        }

        List<Integer>res=new ArrayList<>();
        if(c1>min){
            res.add(e1);
        }
        if(c2>min){
            res.add(e2);
        }
        return res;
    }
}

/*SUBMITTED Solved During Commit-45 TUf challenge 
And Solve by Moores Voting Algorithm Tc:-O(N)
SC:-O(1) 
Check code to understand its easy */
