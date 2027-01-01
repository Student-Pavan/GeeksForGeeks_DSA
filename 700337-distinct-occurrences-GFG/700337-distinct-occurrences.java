class Solution {
    public int subseqCount(String txt, String pat) {
        // code here
        int n = txt.length();
        int m = pat.length();
        
        int[][] dp = new int[n][m];
        
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        
        return solve(0,0,txt,pat,dp);
    }
    
    private int solve(int i, int j, String txt, String pat, int[][] dp){
        if (j == pat.length()) return 1;
        if (i == txt.length()) return 0;
        
        if(dp[i][j] != -1)
            return dp[i][j];
            
            
        if(txt.charAt(i) == pat.charAt(j)){
            return dp[i][j] = solve(i+1,j,txt,pat,dp) + solve(i+1,j+1,txt,pat,dp);
        }
        else{
            return dp[i][j] = solve(i+1,j,txt,pat,dp);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna