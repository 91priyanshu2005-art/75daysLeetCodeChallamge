import java.util.*;
class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();//this ia to store subsets in result name list

        backtrack(nums, 0, new ArrayList<>(), result);//it is to initialized 

        return result;
    }
    void backtrack(int[] nums, int index,List<Integer> arr/*store current subset*/, List<List<Integer>> result)/*strore all the subset */ {//helps generate all possible subsets recursively.
        // Store current subset
        result.add(new ArrayList<>(arr));
        // Try all remaining elements
        for (int i = index; i < nums.length; i++) {
            // Choose
            arr.add(nums[i]);
            // Recursive Call
            backtrack(nums, i + 1, arr, result);//moving forward
            // Backtracking
            arr.remove(arr.size() - 1);
        }
    }
}