import java.util.*;

class Solution {
    private int m, n;
    private int r2, c2;

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 1) {
                    r2 = r;
                    c2 = c;
                    dfs(land, r, c);
                    result.add(new int[]{r, c, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int[][] land, int r, int c) {
        if (r < 0 || r >= m || c < 0 || c >= n || land[r][c] == 0) {
            return;
        }

        // Mark cell as visited by flipping farmland (1) to forested land (0)
        land[r][c] = 0;

        // Update bottom-right boundary coordinates
        r2 = Math.max(r2, r);
        c2 = Math.max(c2, c);

        dfs(land, r + 1, c);
        dfs(land, r - 1, c);
        dfs(land, r, c + 1);
        dfs(land, r, c - 1);
    }
}