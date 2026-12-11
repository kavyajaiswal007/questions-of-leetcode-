class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) return false;
        
        // pref[i] = earliest index in t where s[0..i] finishes matching
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            pref[i] = j;
            if (j < m) j++;
        }
        
        // Case 0: s is already a subsequence of t (0 replacements needed)
        if (pref[n - 1] < m) return true;
        
        // suff[i] = latest index in t where s[i..n-1] starts matching
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            suff[i] = j;
            if (j >= 0) j--;
        }
        
        // Try replacing s[i] for every index i from 0 to n - 1
        for (int i = 0; i < n; i++) {
            int leftEnd = (i == 0) ? -1 : pref[i - 1];
            int rightStart = (i == n - 1) ? m : suff[i + 1];
            
            // Check if left and right parts are valid and leave at least 1 char in t for s[i]
            if (leftEnd < m && rightStart >= 0 && leftEnd + 1 < rightStart) {
                return true;
            }
        }
        
        return false;
    }
}
