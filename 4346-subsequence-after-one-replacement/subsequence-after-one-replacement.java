class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(),m = t.length();
        if (n > m) return false;
        int[] pref = new int[n];
        int[] suff = new int[n];
        Arrays.fill(pref, m);
        Arrays.fill(suff, -1);
        // 1. Greedy match from left: earliest index in t for each s[i]
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) break;
            pref[i] = j++;
        }
        if (pref[n - 1] < m) return true; // Already a subsequence (0 replacements)
        // 2. Greedy match from right: latest index in t for each s[i]
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            suff[i] = j--;
        }

        // 3. Test replacing each s[i]: need at least 1 unused char in t between left & right
        for (int i = 0; i < n; i++) {
            int leftBound = (i == 0) ? -1 : pref[i - 1];
            int rightBound = (i == n - 1) ? m : suff[i + 1];
            if (leftBound < m && rightBound > -1 && rightBound - leftBound > 1) {
                return true;
            }
        }

        return false;
    }
}