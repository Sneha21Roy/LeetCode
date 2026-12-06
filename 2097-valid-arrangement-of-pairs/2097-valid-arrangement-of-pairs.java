
import java.util.*;

class Solution {

    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        // Step 1: Create adjacency list
        Map<Integer, Stack<Integer>> adj = new HashMap<>();

        // Step 2: Calculate indegree and outdegree
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            adj.computeIfAbsent(u, k -> new Stack<>()).push(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Step 3: Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {

            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);

            if (outDegree - inDegree == 1) {
                start = node;
                break;
            }
        }

        // Step 4: DFS
        dfs(start, adj);

        // Step 5: Reverse path
        Collections.reverse(path);

        // Step 6: Build answer
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < path.size() - 1; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    void dfs(int node, Map<Integer, Stack<Integer>> adj) {

        Stack<Integer> stack = adj.get(node);

        while (stack != null && !stack.isEmpty()) {

            int next = stack.pop();

            dfs(next, adj);
        }

        path.add(node);
    }
}
