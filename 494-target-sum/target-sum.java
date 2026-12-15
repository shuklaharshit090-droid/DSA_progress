class Solution {
    public int solve(int nums[],int target,int n){
        if(n==0){
            if(target==0) return 1;
            else return 0;
        }
        // if(memo[n][target]!=-1) return memo[n][target];
            int option1=solve(nums,target-nums[n-1],n-1);
            int option2=solve(nums,target+nums[n-1],n-1);
            return option1+option2;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        // int memo[][]=new int[nums.length+1][target+1];
        // for(int a[]:memo){
        //     Arrays.fill(a,-1);
        // }
        return solve(nums,target,n);
    }
}