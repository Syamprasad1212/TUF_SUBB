class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int thershold=nums.length/2;

        for(int num:nums){
            int count=map.getOrDefault(num,0)+1;
            if(count>thershold){
                return num;
            }
            map.put(num,count);
        }
        return -1;
    }
}

/*Solved using hashmap and Tc:-O(N)
Sc:-O(N)*/
