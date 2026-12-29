class Solution {
    public int findGCD(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
            if(nums[i]<min){
                min=nums[i];
            }
        }
        return gcd(max,min);
         
    }
    public int gcd(int max,int min){
        if(min==0) return max;
        int value=gcd(min,max%min);
        return value;
    }
}