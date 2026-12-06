
class Solution {
    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        // Step 1: Build graph and calculate degrees
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting vertex
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Step 3: DFS using Hierholzer's Algorithm
        dfs(start);

        // Step 4: Reverse the path
        Collections.reverse(path);

        // Step 5: Convert path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node) {

        Stack<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {

            int next = neighbors.pop();

            dfs(next);
        }

        path.add(node);
    }
}
