package pradeepshah.SpringProject.demo.DSA.DP1;

import java.util.Arrays;

/**
 * given length of the rod, and list of price of each piece
 * find
 */

public class rodCutting {
    // top down solution
    static int topDown(int[] prices, int len){
        if(len <= 0){
            return 0;
        }
        int ans = Integer.MIN_VALUE;
        for(int i=0;i<len;i++){
            int cut = i + 1;
             int currAns = prices[i] + topDown(prices, len - cut);
             ans = Math.max(ans, currAns);
        }
        return ans;
    }

    // bottom up dp

    static int bottomUp(int[] prices, int len){
        int[] dp = new int[len + 1];
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;
        for(int l = 1;l<=len;l++){
            for(int i=0;i<l;i++){
                int cut = i + 1;
                dp[l] = Math.max(dp[l] , prices[i] + dp[l - cut]);
            }
        }
        return dp[len];
    }

    public static void main(String[] agrs){
        int n = 8; // length of the rod
        int[] prices = {3,5,8,9,10,17,17,20};

        System.out.println("Max profit: " + topDown(prices,n));
        System.out.println("Max profit bottom-up : " + bottomUp(prices,n));

    }
}
