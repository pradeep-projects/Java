package pradeepshah.SpringProject.demo.DSA.twoPointer;

import java.util.Arrays;

public class LPS {

    int helper(String s, int i, int j, int[][] dp){
        if(i==j){
            dp[i][j] = 1;
            return 1;
        }
        if( i >= s.length() ||  i > j || j < 0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i) == s.charAt(j)){
            dp[i][j] =  helper(s, i + 1 , j - 1, dp) + 2;
        }
        else{
            dp[i][j] = Math.max(helper(s, i + 1, j, dp) , helper(s, i, j - 1, dp));
        }
        return dp[i][j];
    }

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for(int[] temp : dp){
            Arrays.fill(temp, -1);
        }
        return helper(s, 0, s.length() - 1, dp);
    }

    public static void main(String[] agrs){
       String str = "bbbab";

    }
}
