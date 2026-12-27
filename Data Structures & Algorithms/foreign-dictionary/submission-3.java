class Solution {
    public String foreignDictionary(String[] words) {
        // 1. Initialize adjacency list and indegree map for ONLY unique characters present
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();

        for (String word : words) {
            for (char c : word.toCharArray()) {
                adj.putIfAbsent(c, new HashSet<>());
                indegree.putIfAbsent(c, 0);
            }
        }

        // 2. Build directed edges from adjacent word pairs
        for (int i = 0; i < words.length - 1; i++) {
            String s1 = words[i];
            String s2 = words[i + 1];

            // Invalid prefix case: e.g., "abc" followed by "ab"
            if (s1.length() > s2.length() && s1.startsWith(s2)) {
                return "";
            }

            int len = Math.min(s1.length(), s2.length());
            for (int ptr = 0; ptr < len; ptr++) {
                char c1 = s1.charAt(ptr);
                char c2 = s2.charAt(ptr);
                if (c1 != c2) {
                    // Use Set.add() to avoid double-counting duplicate edges in indegree
                    if (adj.get(c1).add(c2)) {
                        indegree.put(c2, indegree.get(c2) + 1);
                    }
                    break;
                }
            }
        }

        // 3. Kahn's Algorithm (BFS Topological Sort) - same logic as your screenshot
        Queue<Character> q = new LinkedList<>();
        for (char c : indegree.keySet()) {
            if (indegree.get(c) == 0) {
                q.add(c);
            }
        }

        StringBuilder ans = new StringBuilder();
        while (!q.isEmpty()) {
            char node = q.poll();
            ans.append(node);

            for (char neighbor : adj.get(node)) {
                indegree.put(neighbor, indegree.get(neighbor) - 1);
                if (indegree.get(neighbor) == 0) {
                    q.add(neighbor);
                }
            }
        }

        // 4. Cycle check: if we couldn't visit all unique characters, a cycle exists
        if (ans.length() < indegree.size()) {
            return "";
        }

        return ans.toString();
    }
}