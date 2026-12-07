public class LongestCommonSubstring {
    public static int lcs(String s1,String s2){
        int n=s1.length();
        int m=s2.length();
        int ans=0;
        int dp[][]=new int[n+1][m+1];
        
        //initialization agar ek string bhi empty hui toh answer 0 hoga 
        for(int i=0;i<n+1;i++){
            for(int j=0;j<m+1;j++){
                dp[i][j]=0;
            }
        }

        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){

                // agar string ke character same ho jaye toh +1 kar do aur fir uske baad ki strings ke 
                // liye check kar lo n-1,m-1 jo ki i,j hai question me
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                 dp[i][j]=dp[i-1][j-1]+1;
                 if(ans<dp[i][j]){
                    ans=dp[i][j];
                 }
                }
                else{
                     dp[i][j]=0;  //agar String ke character different hai toh counter ko 0 set kar do fir double se
                            //  check karo bachi hui string ke liye
                }
            }
        }
        return ans;
    }
    public static void main(String args[]){
        String s1="ABCDE";
        String s2="ABGCE";
        System.out.println(lcs(s1,s2));
    }
}


// Longest Common Substring – Short Notes
// - Meaning: Do strings mein sabse lamba common continuous part find karna.
// - dp[i][j] = dono strings ke first i aur j characters ka longest common substring ending at those positions.
// - If characters match:
//   dp[i][j] = 1 + dp[i-1][j-1]
// - If characters don't match:
//   dp[i][j] = 0 (continuity break ho jaati hai).
// - Initialization: First row aur first column = 0.
// - Answer: ans variable mein maximum DP value store karo.
// - Time Complexity: O(n × m)
// - Space Complexity: O(n × m)
// LCS vs Longest Common Substring yaad rakho:
// - LCS (Subsequence): Mismatch par max(top, left).
// - Substring: Mismatch par 0.

// Dry Run
// Input:
// s1 = "ABCDE"
// s2 = "ABGCE"


// - n = 5
// - m = 5
// - Initially ans = 0
// Step 1: Matching characters
// i	j	s1[i-1]	s2[j-1] 	Condition	dp[i][j]	ans
// 1	1	A	       A	   Same	            1	     1
// 2	2	B	       B	  Same	            2	     2
// 3	3	C	       G	 Different	        0	     2
// 4	4	D	       C	 Different	        0	     2
// 5	5	E	       E	   Same	            1	     2