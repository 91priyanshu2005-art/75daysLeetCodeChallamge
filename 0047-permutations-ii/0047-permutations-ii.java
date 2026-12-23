import java.util.*;

class Solution {

    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(nums, 0, result);

        return result;
    }

    public void backtrack(int nums[], int index, List<List<Integer>> result) {

        if (index == nums.length) {

            List<Integer> temp = new ArrayList<>();
          
            for (int i = 0; i < nums.length; i++) {
                 
                temp.add(nums[i]);
            
            }

            result.add(temp);
            return;
        }
        
        HashSet<Integer> set = new HashSet<>();
        for (int i = index; i < nums.length; i++) {
              if (set.contains(nums[i])) 

            {
                continue;
            }
           set.add(nums[i]);
            // Choose
            swap(nums, index, i);

            // Recursion
            backtrack(nums, index + 1, result);

            // Backtracking (Undo Swap)
            swap(nums, index, i);
        }
    }

    public void swap(int[] nums, int i, int j) {

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}