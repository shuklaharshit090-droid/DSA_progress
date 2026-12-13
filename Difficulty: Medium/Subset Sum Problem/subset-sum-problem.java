class Solution {
    static boolean helper(int arr[], int sum, int n, int memo[][]) {

        if(sum == 0) return true;
        if(n == 0) return false;

        if(memo[n][sum] != -1)
            return memo[n][sum] == 1;
        boolean ans;

        if(arr[n-1] <= sum) {
            boolean include = helper(arr, sum-arr[n-1], n-1, memo);
            boolean exclude = helper(arr, sum, n-1, memo);

            ans = include || exclude;
        }
        else {
            ans = helper(arr, sum, n-1, memo);
        }

        memo[n][sum] = ans ? 1 : 0;

        return ans;
    }

    static Boolean isSubsetSum(int arr[], int sum) {
        int n = arr.length;

        int memo[][] = new int[n+1][sum+1];

        for(int a[] : memo) {
            Arrays.fill(a, -1);
        }

        return helper(arr, sum, n, memo);
    }
}