class Solution {
    int index = 0;

    public String decodeString(String s) {
        return solve(s);
    }

    public String solve(String s) {

        StringBuilder result = new StringBuilder();
        int num = 0;

        while (index < s.length()) {

            char ch = s.charAt(index);

            // If character is a digit
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
                index++;
            }

            // If opening bracket, recursively decode
            else if (ch == '[') {
                index++;

                String decoded = solve(s);

                for (int i = 0; i < num; i++) {
                    result.append(decoded);
                }

                num = 0;
            }

            // If closing bracket, return current result
            else if (ch == ']') {
                index++;
                return result.toString();
            }

            // If normal character
            else {
                result.append(ch);
                index++;
            }
        }

        return result.toString();
    }
}