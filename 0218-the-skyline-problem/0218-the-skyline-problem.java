
import java.util.*;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {

        List<List<Integer>> result = new ArrayList<>();

        List<int[]> events = new ArrayList<>();

        // Create start and end events
        for (int[] building : buildings) {
            events.add(new int[]{building[0], building[2]});
            events.add(new int[]{building[1], -building[2]});
        }

        // Sort events by x-coordinate
        events.sort((a, b) -> Integer.compare(a[0], b[0]));

        // TreeMap stores height and its frequency
        TreeMap<Integer, Integer> heights = new TreeMap<>();

        // Ground level
        heights.put(0, 1);

        int prevHeight = 0;
        int i = 0;

        while (i < events.size()) {

            int x = events.get(i)[0];

            // Process all events at the same x-coordinate
            while (i < events.size() && events.get(i)[0] == x) {

                int h = events.get(i)[1];

                if (h > 0) {
                    // Building starts
                    heights.put(h, heights.getOrDefault(h, 0) + 1);
                } 
                else {
                    // Building ends
                    int height = -h;
                    int count = heights.get(height);

                    if (count == 1) {
                        heights.remove(height);
                    } else {
                        heights.put(height, count - 1);
                    }
                }

                i++;
            }

            // Get current maximum height
            int currentHeight = heights.lastKey();

            // Add key point only when height changes
            if (currentHeight != prevHeight) {
                result.add(Arrays.asList(x, currentHeight));
                prevHeight = currentHeight;
            }
        }

        return result;
    }
}
