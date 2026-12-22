import java.util.*;

class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if (digits.length() == 0) {
            return result;
        }

        String arr[] = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        backtrack(digits, 0, "", arr, result);

        return result;
    }

    public void backtrack(String digits, int index,
                          String current, String arr[],
                          List<String> result) {

        // Base Case
        if (index == digits.length()) {
            result.add(current);
            return;
        }

        // Get letters corresponding to current digit
        String letter = arr[digits.charAt(index) - '0'];

        // Try every letter
        for (int i = 0; i < letter.length(); i++) {

            char temp = letter.charAt(i);

            // Recursive Call
            backtrack(digits, index + 1,
                      current + temp, arr, result);
        }
    }
}