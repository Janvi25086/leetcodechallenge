
import java.util.*;

class Solution {
    public boolean containsNearbyAlmostDuplicate(
        int[] nums, int indexDiff, int valueDiff) {

        if (indexDiff <= 0 || valueDiff < 0) {
            return false;
        }

        Map<Long, Long> map = new HashMap<>();

        long bucketSize = (long) valueDiff + 1;

        for (int i = 0; i < nums.length; i++) {

            long num = nums[i];

            // Calculate bucket ID
            long id = num / bucketSize;

            // Correct negative bucket calculation
            if (num < 0) {
                id--;
            }

            // Same bucket
            if (map.containsKey(id)) {
                return true;
            }

            // Previous bucket
            if (map.containsKey(id - 1) &&
                num - map.get(id - 1) <= valueDiff) {
                return true;
            }

            // Next bucket
            if (map.containsKey(id + 1) &&
                map.get(id + 1) - num <= valueDiff) {
                return true;
            }

            // Store current number
            map.put(id, num);

            // Remove element outside sliding window
            if (i >= indexDiff) {
                long oldNum = nums[i - indexDiff];
                long oldId = oldNum / bucketSize;

                if (oldNum < 0) {
                    oldId--;
                }

                map.remove(oldId);
            }
        }

        return false;
    }
}
