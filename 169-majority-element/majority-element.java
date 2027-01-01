class Solution {
    public int majorityElement(int[] nums) {
      if(nums.length==1) return nums[0];
      int count=1;
      int num=nums[0];
      for(int i=1;i<nums.length;i++)
      {
        if(nums[i]==num){
            count++;
            if(count>(int)(nums.length/2)) return num;
        }
        else if(count==0){
         num=nums[i];
         count=1;
        }
        else{
            count--;
        }
      }  
      return num;
    }
}