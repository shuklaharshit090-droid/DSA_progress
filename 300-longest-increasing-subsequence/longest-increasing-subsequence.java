class Solution {
    public int solve(int prev,int curr,int nums[],int memo[][]){
        if(curr==nums.length) return 0;
        if(memo[prev+1][curr]!=-1) return memo[prev+1][curr];
        int take=Integer.MIN_VALUE;
        if(prev==-1||nums[curr]>nums[prev]){
            take=1+solve(curr,curr+1,nums,memo);
            int nottake=solve(prev,curr+1,nums,memo);
            return memo[prev+1][curr]=Math.max(nottake,take);
        }
        else{
        return memo[prev+1][curr]=solve(prev,curr+1,nums,memo);
        }
    }
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int memo[][]=new int[n+1][n];
        for(int a[]:memo){
            Arrays.fill(a,-1);
        }
        return solve(-1,0,nums,memo);
    }
}