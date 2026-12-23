import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long currentAppeal = 0;
        long totalAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            currentAppeal += i - lastSeen[ch];

            totalAppeal += currentAppeal;

            lastSeen[ch] = i;
        }

        return totalAppeal;
    }
}