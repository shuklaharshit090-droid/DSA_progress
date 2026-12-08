class Solution {
    public int helper(int arr[],int memo[],int index){
        if(index<0) return 0;
        if(index==0) return memo[index]=arr[0];
        if(memo[index]!=-1) return memo[index];
        int take=arr[index]+helper(arr,memo,index-2);
        int nottake=helper(arr,memo,index-1);
        return memo[index]=Math.max(take,nottake);
    }
    public int findMaxSum(int arr[]) {
        if(arr.length==1) return arr[0];
        int memo[]=new int[arr.length+1];
        Arrays.fill(memo,-1);
        return helper(arr,memo,arr.length-1);
    }
}