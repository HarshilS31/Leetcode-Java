class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            int len = stack.length();
            if (len > 0) {
                int diff = Math.abs(stack.charAt(len - 1) - c);
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(len - 1);
                    continue;
                }
            }
            stack.append(c);
        }
        return stack.toString();
    }
}