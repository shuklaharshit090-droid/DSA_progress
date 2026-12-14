class Solution {
    public int solve(int nums[],int target,int n){
        if(n==0){
            if(target==0) return 1;
            else return 0;
        }
            int option1=solve(nums,target-nums[n-1],n-1)+nums[n-1];
            int option2=solve(nums,target+nums[n-1],n-1)-nums[n-1];
            return option1+option2;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        return solve(nums,target,n);
    }
}