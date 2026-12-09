
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store direct replacement mappings
        for (char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible window
        for (int i = 0; i <= n - m; i++) {

            boolean matched = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                // Same characters need no replacement
                if (a == b) {
                    continue;
                }

                // Only direct replacement is allowed
                if (!map[a][b]) {
                    matched = false;
                    break;
                }
            }

            if (matched) {
                return true;
            }
        }

        return false;
    }
}
