class Solution {
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int total=0;
        for(int num:nums){
            total+=num;
        }
        if(total%2!=0) return false;
        int target=total/2;
        int[][] dp=new int[n][target+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(nums,n-1,target,dp);
    }
    public boolean solve(int[] nums,int i,int target,int[][] dp){
        if(target==0) return false;
        if(i==0){
            return nums[0]==target;
        }
        if(dp[i][target]!=-1) return dp[i][target]==1;
        boolean pick=false;
        if(nums[i]<=target){
            pick=solve(nums,i-1,target-nums[i],dp);
        }
        boolean notpick=solve(nums,i-1,target,dp);
        dp[i][target]=(pick || notpick)?1:0;
        return dp[i][target]==1;
    }
}