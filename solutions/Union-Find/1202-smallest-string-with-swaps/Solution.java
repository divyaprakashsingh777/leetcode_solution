
import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            graph[a].add(b);
            graph[b].add(a);
        }

        boolean[] visited = new boolean[n];
        char[] result = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                ArrayList<Integer> indexes = new ArrayList<>();
                ArrayList<Character> chars = new ArrayList<>();

                dfs(i, graph, visited, indexes);

                for (int index : indexes) {
                    chars.add(result[index]);
                }

                Collections.sort(chars);
                Collections.sort(indexes);

                for (int j = 0; j < indexes.size(); j++) {
                    result[indexes.get(j)] = chars.get(j);
                }
            }
        }

        return new String(result);
    }

    public void dfs(int node, List<Integer>[] graph,
                    boolean[] visited, List<Integer> indexes) {

        visited[node] = true;
        indexes.add(node);

        for (int next : graph[node]) {
            if (!visited[next]) {
                dfs(next, graph, visited, indexes);
            }
        }
    }
}
