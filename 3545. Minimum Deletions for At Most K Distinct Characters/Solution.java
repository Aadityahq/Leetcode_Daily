import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];
        int distinct = 0;

        // Count character frequencies
        for (char ch : s.toCharArray()) {

            if (freq[ch - 'a'] == 0) {
                distinct++;
            }

            freq[ch - 'a']++;
        }

        // No deletions required
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        int deletions = 0;

        // Remove characters with minimum frequency
        for (int count : freq) {

            if (distinct <= k) {
                break;
            }

            if (count > 0) {
                deletions += count;
                distinct--;
            }
        }

        return deletions;
    }
}