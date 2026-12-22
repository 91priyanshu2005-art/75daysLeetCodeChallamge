import java.util.*;

class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(candidates, target, 0,
                  new ArrayList<>(), result);

        return result;
    }

    public void backtrack(int[] candidates, int target,
                          int index, List<Integer> current,
                          List<List<Integer>> result) {

        // Base Case: Target achieved
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Base Case: Target exceeded
        if (target < 0) {
            return;
        }

        for (int i = index; i < candidates.length; i++) {

            // Choose
            current.add(candidates[i]);

            // Recursion: Same index because reuse is allowed
            backtrack(candidates, target - candidates[i],
                      i, current, result);

            // Backtracking: Undo the choice
            current.remove(current.size() - 1);
        }
    }
}