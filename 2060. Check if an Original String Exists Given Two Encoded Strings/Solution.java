class Solution {

    private String s1, s2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        memo = new Boolean[s1.length() + 1]
                          [s2.length() + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {

        // Base case
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int index = diff + 1000;

        // Return previously calculated result
        if (memo[i][j][index] != null) {
            return memo[i][j][index];
        }

        // Case 1: Process digits in s1
        if (diff <= 0) {
            int num = 0;

            for (int k = i; k < s1.length()
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + num)) {
                    return memo[i][j][index] = true;
                }
            }
        }

        // Case 2: Process digits in s2
        if (diff >= 0) {
            int num = 0;

            for (int k = j; k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - num)) {
                    return memo[i][j][index] = true;
                }
            }
        }

        // Case 3: s1 needs to catch up
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1)) {
                return memo[i][j][index] = true;
            }
        }

        // Case 4: s2 needs to catch up
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1)) {
                return memo[i][j][index] = true;
            }
        }

        // Case 5: Both strings are aligned
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(i + 1, j + 1, 0)) {
                return memo[i][j][index] = true;
            }
        }

        return memo[i][j][index] = false;
    }
}