
import java.util.*;

class Solution {

    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(1, k, n, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(int start, int k, int target,
                           List<Integer> path,
                           List<List<Integer>> result) {

        // If k numbers are selected
        if (path.size() == k) {

            if (target == 0) {
                result.add(new ArrayList<>(path));
            }

            return;
        }

        // Try numbers from start to 9
        for (int i = start; i <= 9; i++) {

            // If number is greater than remaining target
            if (i > target) {
                break;
            }

            path.add(i);

            // Move to next number (i + 1)
            backtrack(i + 1, k, target - i, path, result);

            // Backtracking
            path.remove(path.size() - 1);
        }
    }
}
