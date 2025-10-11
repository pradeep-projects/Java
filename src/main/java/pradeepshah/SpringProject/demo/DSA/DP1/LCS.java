package pradeepshah.SpringProject.demo.DSA.DP1;

/**
 * Input: text1 = "abcde", text2 = "ace"
 * Output: 3
 * Explanation: The longest common subsequence is "ace" and its length is 3.
 */
public class LCS {
    int bottomUp(String text1, String text2){
        int m = text1.length();
        int n = text2.length();

        // dp[i][j] = LCS length of text1[0..i-1] and text2[0..j-1]
        int[][] dp = new int[m + 1][n + 1];

        // no need to fill with -1, default 0 is correct for base cases

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];

    }
 // space optimised
    public int longestCommonSubsequence(String text1, String text2) {
        // ensure text2 is the smaller string to save space
        if (text1.length() < text2.length()) {
            String temp = text1;
            text1 = text2;
            text2 = temp;
        }

        int m = text1.length();
        int n = text2.length();

        int[] dp = new int[n + 1]; // only one row needed

        for (int i = 1; i <= m; i++) {
            int prev = 0; // stores dp[j-1] from previous row
            for (int j = 1; j <= n; j++) {
                int temp = dp[j]; // store current dp[j] before updating
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[j] = 1 + prev;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prev = temp; // update prev for next column
            }
        }

        return dp[n];
    }

    // top down approach
    int helper(String text1, String text2, int i, int j, int[][] dp){
        // base case
        if(i >= text1.length() || j >= text2.length()){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        // if two chars are equal
        if(text1.charAt(i) == text2.charAt(j)){
            return dp[i][j] = 1  + helper(text1, text2, i + 1, j + 1, dp);
        }
        else{
            return dp[i][j] = Math.max(helper(text1, text2, i, j + 1, dp), helper(text1, text2, i + 1, j, dp));
        }
    }
}
