
class Solution {
    public String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            int n = stack.length();

            if (n > 0) {

                char last = stack.charAt(n - 1);

                int diff = Math.abs(ch - last);

                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(n - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}
