class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Count regular pyramids (apex at top, expanding downward)
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && c > 0 && c + 1 < n) {
                        int minSub = Math.min(
                            dp[r + 1][c - 1],
                            Math.min(dp[r + 1][c], dp[r + 1][c + 1])
                        );
                        dp[r][c] = 1 + minSub;
                    } else {
                        dp[r][c] = 1;
                    }
                    total += dp[r][c] - 1;
                }
            }
        }

        // 2. Count inverse pyramids (apex at bottom, expanding upward)
        int[][] invDp = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && c > 0 && c + 1 < n) {
                        int minSub = Math.min(
                            invDp[r - 1][c - 1],
                            Math.min(invDp[r - 1][c], invDp[r - 1][c + 1])
                        );
                        invDp[r][c] = 1 + minSub;
                    } else {
                        invDp[r][c] = 1;
                    }
                    total += invDp[r][c] - 1;
                }
            }
        }

        return total;
    }
}