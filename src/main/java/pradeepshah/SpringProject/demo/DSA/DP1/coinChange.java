package pradeepshah.SpringProject.demo.DSA.DP1;

import java.util.*;
class coinChange {
    int helper(int[] coins, int amount){
        if(amount == 0){
            return 0;
        }
        if(amount < 0){
            return Integer.MAX_VALUE;
        }
        int minCouns = Integer.MAX_VALUE;
        for(int i=0;i<coins.length;i++){
            int count = helper(coins, amount-coins[i]);
            minCouns = Math.min(minCouns, count==Integer.MAX_VALUE ? count : count + 1);
        }
        return minCouns;
    }
    public int coinChange(int[] coins, int amount) {
        // bottom up dp,
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for(int i = 1;i<=amount;i++){
            for(int j = 0;j<coins.length;j++){
                if(coins[j] <= i){
                    dp[i] = Math.min(dp[i] , dp[i - coins[j]]  == Integer.MAX_VALUE?dp[i - coins[j]]  :dp[i - coins[j]]  + 1);
                }
            }
        }
        return (dp[amount]== Integer.MAX_VALUE )? -1 :  dp[amount];
    }
}