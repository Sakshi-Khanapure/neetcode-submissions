class Solution {
    public boolean validTree(int n, int[][] edges) {

        /*A Graph is valid tree if 
       1.Exact Edge Count (edges.length == n - 1):Fewer than $n - 1$ edges guarantees the graph is disconnected (multiple components).More than $n - 1$ edges guarantees the graph contains at least one cycle.Checking this first gives an instant $O(1)$ early exit.
       2. Fully Connected (All $n$ nodes are reachable from a single starting node, e.g., node 0):Run a traversal (BFS or DFS) starting from node 0 and count how many unique nodes are visited (visited.size() == n).Why this automatically guarantees no cycles: Mathematically, any connected graph with $n$ nodes and $n - 1$ edges is guaranteed to be acyclic. You don't even need extra parent-tracking logic to detect cycles once edges.length == n - 1 is verified.
        */

        // A tree with n nodes has exactly n-1 edges
        if (edges.length != n - 1) return false;

        // Build adjacency list
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        // BFS to check connectivity
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(0);
        visited[0] = true;
        int count = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            count++;
            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }

        return count == n;
    }
}