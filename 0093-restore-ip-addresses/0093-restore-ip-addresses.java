
import java.util.*;

class Solution {

    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();

        // A valid IP contains 4 parts, each with 1-3 digits
        if (s.length() < 4 || s.length() > 12) {
            return result;
        }

        backtrack(s, 0, 0, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(String s, int index, int parts,
                           List<String> path, List<String> result) {

        // If 4 parts are formed
        if (parts == 4) {
            if (index == s.length()) {
                result.add(String.join(".", path));
            }
            return;
        }

        // Try taking 1, 2, or 3 digits
        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length()) {
                break;
            }

            String part = s.substring(index, index + len);

            // Leading zero check
            if (part.length() > 1 && part.charAt(0) == '0') {
                continue;
            }

            int value = Integer.parseInt(part);

            // Value must be between 0 and 255
            if (value > 255) {
                continue;
            }

            path.add(part);

            backtrack(s, index + len, parts + 1, path, result);

            // Backtracking
            path.remove(path.size() - 1);
        }
    }
}
