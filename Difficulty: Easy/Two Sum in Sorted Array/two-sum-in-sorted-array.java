class Solution {
    public ArrayList<Integer> twoSum(int[] nums, int target) {
        ArrayList<Integer>ans=new ArrayList<>();
        int i=0;
        int j=nums.length-1;
        while(i<j){
            if(nums[i]+nums[j]==target){
                ans.add(i+1);
                ans.add(j+1);
                return ans;
            }
            else if(nums[i]+nums[j]>target){
                j--;
            }
            else{
                i++;
            }
        }
        ans.add(-1);
        ans.add(-1);
        return ans;
    }
}