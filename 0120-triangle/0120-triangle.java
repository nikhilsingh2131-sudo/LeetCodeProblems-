class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {

        int n = triangle.size();

        int[][] dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dp[0][0] = triangle.get(0).get(0);

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j <= i; j++) {

                // Down
                dp[i + 1][j] = Math.min(
                    dp[i + 1][j],
                    dp[i][j] + triangle.get(i + 1).get(j)
                );

                // Diagonal
                dp[i + 1][j + 1] = Math.min(
                    dp[i + 1][j + 1],
                    dp[i][j] + triangle.get(i + 1).get(j + 1)
                );
            }
        }

        int ans = Integer.MAX_VALUE;

        for (int j = 0; j < n; j++) {
            ans = Math.min(ans, dp[n - 1][j]);
        }

        return ans;
    }
}