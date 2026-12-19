
import java.util.*;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            // Check if number already exists
            if (map.containsKey(nums[i])) {

                int previousIndex = map.get(nums[i]);

                // Check index difference
                if (i - previousIndex <= k) {
                    return true;
                }
            }

            // Update the latest index
            map.put(nums[i], i);
        }

        return false;
    }
}
