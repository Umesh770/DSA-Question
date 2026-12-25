class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int val=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        for(int i=0;i<n;i++){
            if(map.get(nums[i])>n/2){
                val=nums[i];
            }
        }
        return val;
    }
}