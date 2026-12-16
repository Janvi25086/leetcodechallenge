
import java.util.*;

class Solution {
    public boolean containsDuplicate(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {

            // If element already exists
            if (!set.add(num)) {
                return true;
            }
        }

        return false;
    }
}
