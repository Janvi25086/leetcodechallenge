import java.util.*;

class Solution {
    Map<String, Boolean> memo = new HashMap<>();

    public boolean isScramble(String s1, String s2) {
        if (s1.equals(s2)) {
            return true;
        }

        if (s1.length() != s2.length()) {
            return false;
        }

        String key = s1 + "#" + s2;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Check whether both strings have the same characters
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (!Arrays.equals(a, b)) {
            memo.put(key, false);
            return false;
        }

        int n = s1.length();

        // Try every possible split
        for (int i = 1; i < n; i++) {

            // Case 1: Without swapping
            boolean withoutSwap =
                isScramble(s1.substring(0, i),
                           s2.substring(0, i)) &&
                isScramble(s1.substring(i),
                           s2.substring(i));

            // Case 2: With swapping
            boolean withSwap =
                isScramble(s1.substring(0, i),
                           s2.substring(n - i)) &&
                isScramble(s1.substring(i),
                           s2.substring(0, n - i));

            if (withoutSwap || withSwap) {
                memo.put(key, true);
                return true;
            }
        }

        memo.put(key, false);
        return false;
    }
}