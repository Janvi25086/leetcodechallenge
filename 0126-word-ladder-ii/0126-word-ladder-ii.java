
import java.util.*;

class Solution {

    Map<String, List<String>> parents = new HashMap<>();
    List<List<String>> result = new ArrayList<>();

    public List<List<String>> findLadders(
        String beginWord,
        String endWord,
        List<String> wordList) {

        Set<String> dict = new HashSet<>(wordList);

        if (!dict.contains(endWord)) {
            return result;
        }

        // BFS
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(beginWord);
        visited.add(beginWord);

        boolean found = false;

        while (!queue.isEmpty() && !found) {

            int size = queue.size();

            Set<String> levelVisited = new HashSet<>();

            for (int i = 0; i < size; i++) {

                String word = queue.poll();
                char[] chars = word.toCharArray();

                for (int j = 0; j < chars.length; j++) {

                    char original = chars[j];

                    for (char c = 'a'; c <= 'z'; c++) {

                        if (c == original) {
                            continue;
                        }

                        chars[j] = c;

                        String next = new String(chars);

                        if (dict.contains(next) &&
                            !visited.contains(next)) {

                            // Store parent
                            parents.computeIfAbsent(
                                next, k -> new ArrayList<>()
                            ).add(word);

                            // Add word only once per level
                            if (levelVisited.add(next)) {
                                queue.offer(next);
                            }

                            if (next.equals(endWord)) {
                                found = true;
                            }
                        }
                    }

                    chars[j] = original;
                }
            }

            // Mark all words visited after this level
            visited.addAll(levelVisited);
        }

        // DFS to generate all shortest paths
        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);

            dfs(endWord, beginWord, path);
        }

        return result;
    }

    private void dfs(
        String word,
        String beginWord,
        List<String> path) {

        if (word.equals(beginWord)) {

            List<String> answer = new ArrayList<>(path);
            Collections.reverse(answer);

            result.add(answer);
            return;
        }

        if (!parents.containsKey(word)) {
            return;
        }

        for (String parent : parents.get(word)) {

            path.add(parent);

            dfs(parent, beginWord, path);

            path.remove(path.size() - 1);
        }
    }
}
