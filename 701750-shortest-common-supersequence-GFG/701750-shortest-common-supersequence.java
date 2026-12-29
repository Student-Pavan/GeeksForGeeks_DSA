class Solution {
  public int shortestSupersequence(String s1, String s2) {
    // code here
    int m = s1.length();
    int n = s2.length();

    int[][] dp = new int[m + 1][n + 1];

    for (int[] row : dp)
      Arrays.fill(row, -1);

    return (m + n) - solve(m - 1, n - 1, s1, s2, dp);
    
}

  private int solve(int i, int j, String s1, String s2, int[][] dp) {
    if (i < 0 || j < 0)
      return 0;

    if (dp[i][j] != -1) {
      return dp[i][j];
    }
    if (s1.charAt(i) == s2.charAt(j)) {
      return dp[i][j] = 1 + solve(i - 1, j - 1, s1, s2, dp);
    } else
      return dp[i][j] = Math.max(solve(i - 1, j, s1, s2, dp),
                                 solve(i, j - 1, s1, s2, dp));
  }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna