class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] pr = new int[n];
        Arrays.fill(pr, 100001);
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i))
                j++;

            if (j == m)
                break;

            pr[i] = j + 1;
            j++;
        }

        int[] suf = new int[n];
        Arrays.fill(suf, -1);
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i))
                j--;

            if (j < 0)
                break;

            suf[i] = j - 1;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int l = (i - 1 >= 0) ? pr[i - 1] : 0;
            int r = (i + 1 < n) ? suf[i + 1] : m - 1;

            if (l <= r)
                return true;
        }

        return false;
    }
}