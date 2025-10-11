package pradeepshah.SpringProject.demo.DSA.DP1;


import java.util.Arrays;


/**
 * Input: nums = [10,9,2,5,3,7,101,18]
 * Output: 4
 * Explanation: The longest increasing subsequence is [2,3,7,101], therefore the length is 4.
  */
class LIS {

    int helper(int[] nums, int i, int prev, int[][] dp){
        if(i >= nums.length){
            return 0;
        }
        if(dp[i][prev + 1] != -1){
            return dp[i][prev + 1];
        }
        int include = 0, exclude = 0;
        if( prev == -1 || nums[i] > nums[prev]){
            // include
            include = 1 + helper(nums, i + 1, i, dp);
        }
        // exclude
        exclude = helper(nums, i + 1, prev,dp);
        return dp[i][prev + 1] = Math.max(include, exclude);
    }

    // bottom up approach
    public int lengthOfLIS(int[] nums) {
        // memoization
        int n = nums.length;
        //int[][] dp = new int[nums.length + 1][nums.length + 2];
        // for(int i=0;i <= nums.length;i++){
        //     for(int j=0;j<=nums.length;j++)
        //         dp[i][j] = -1;
        // }
        int[] dp = new int[n];
        int ans=1;
        Arrays.fill(dp, 1);
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[i] > nums[j]){
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                    ans = Math.max(ans, dp[i]); // finding ans, because we do not know where lis will end
                }
            }
        }
        return ans; //  we can not return dp[n-1] , because we do not know where lis will end
    }
}
