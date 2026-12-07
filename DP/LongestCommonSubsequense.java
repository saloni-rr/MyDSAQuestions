
public class LongestCommonSubsequense {

    public static int lcsNom(String str1, String str2) {

        int n = str1.length();
        int m = str2.length();

        int dp[][] = new int[n+1][m+1];

        // Initialization
        for(int i = 0; i <= n; i++) {
            for(int j = 0; j <= m; j++) {
                dp[i][j] = 0;
            }
        }

        for(int i = 1; i <= n; i++) {

            for(int j = 1; j <= m; j++) {

                if(str1.charAt(i-1) == str2.charAt(j-1)) {

                    dp[i][j] = 1 + dp[i-1][j-1];

                } else {

                    int ans1 = dp[i][j-1];
                    int ans2 = dp[i-1][j];

                    dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }

        return dp[n][m];
    }

    public static void main(String args[]) {

        String str1 = "abcd";
        String str2 = "abc";

        System.out.println(lcsNom(str1, str2));
    }
}
// LCS – Longest Common Subsequence

// 1. Question kya hai?
// Do strings di hongi. Hume find karna hai ki dono strings mein longest common subsequence ki length kitni hai.
// Example:
// str1 = "abcd";
// str2 = "abc";
// Common subsequence = "abc"
// Answer = 3

// 2. Important concept
// - Subsequence mein characters ka order same hona chahiye.
// - Characters continuous hona zaroori nahi hai.
// - Same character ko ek baar count karte hain.
// Example: "abcde" aur "ace" → LCS = "ace" → length 3.

// 3. DP meaning
// dp[i][j] = First string ke first i characters aur second string ke first j characters ki LCS length

// 4.LCS ka main logic yaad rakho
//     Condition	                  Formula
// Characters same	            1 + dp[i-1][j-1]
// Characters different	       Math.max(dp[i-1][j], dp[i][j-1])