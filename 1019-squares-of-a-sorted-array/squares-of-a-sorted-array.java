class Solution {
    public int[] sortedSquares(int[] nums) {
        int ans[]=new int[nums.length];
        int i=0;
        int j=nums.length-1;
        int k=ans.length-1;
        while(i<=j){
            if(Math.abs(nums[i])>=Math.abs(nums[j])){
                ans[k]=(int)Math.pow(nums[i],2);
                k--;
                i++;
            }
            else{
                ans[k]=(int)Math.pow(nums[j],2);
                k--;
                j--;
            }
        }
        return ans;
    }
}