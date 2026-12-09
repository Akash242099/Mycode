class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
          int n = s.length();
          int  m = sub.length();
        boolean[][] ch = new boolean[130][130];
        for (int c = 0; c < 128; ++c) {
            ch[c][c] = true;
        }
        for (char[] x: mappings) {
            ch[x[0]][x[1]] = true;
        }
        for (int i = 0; i <= n - m; ++i) {
            int j = 0;
            while (j < m && ch[sub.charAt(j)][s.charAt(i + j)]) {
                ++j;
            }
            if (j == m) return true;
        }
        return false;
    }
}