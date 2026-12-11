
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        // Find earliest positions for matching prefix
        int i = 0;

        for (int j = 0; j < m; j++) {
            if (i < n && s.charAt(i) == t.charAt(j)) {
                left[i] = j;
                i++;
            }
        }

        // Find latest positions for matching suffix
        i = n - 1;

        for (int j = m - 1; j >= 0; j--) {
            if (i >= 0 && s.charAt(i) == t.charAt(j)) {
                right[i] = j;
                i--;
            }
        }

        // Try replacing each character of s
        for (int k = 0; k < n; k++) {

            int leftPos = (k == 0) ? -1 : left[k - 1];
            int rightPos = (k == n - 1) ? m : right[k + 1];

            if (leftPos == -1 && k != 0) {
                continue;
            }

            if (rightPos == -1 && k != n - 1) {
                continue;
            }

            if (rightPos - leftPos >= 2) {
                return true;
            }
        }

        return false;
    }
}
