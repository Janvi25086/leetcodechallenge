
import java.util.*;

class Solution {
    public List<String> summaryRanges(int[] nums) {

        List<String> result = new ArrayList<>();

        int n = nums.length;
        int i = 0;

        while (i < n) {

            int start = nums[i];

            // Find the end of the consecutive range
            while (i < n - 1 &&
                   (long) nums[i + 1] - nums[i] == 1) {
                i++;
            }

            int end = nums[i];

            // Single number or range
            if (start == end) {
                result.add(String.valueOf(start));
            } else {
                result.add(start + "->" + end);
            }

            // Move to the next range
            i++;
        }

        return result;
    }
}
