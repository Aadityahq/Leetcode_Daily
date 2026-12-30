import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Count the frequency of each string
        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        // Step 2: Find the kth distinct string
        for (String str : arr) {
            if (map.get(str) == 1) {
                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        // Step 3: Fewer than k distinct strings
        return "";
    }
}