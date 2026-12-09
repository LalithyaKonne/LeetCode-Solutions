class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // canMap[oldCh][targetCh] is true if targetCh is either oldCh itself
        // or a valid single-step replacement from mappings.
        boolean[][] canMap = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            canMap[c][c] = true;
        }
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        for (int start = 0; start <= n - m; start++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(start + j);
                if (!canMap[subChar][sChar]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}