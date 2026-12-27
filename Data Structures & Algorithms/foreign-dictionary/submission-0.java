class Solution {
    private boolean dfs(char node, Map<Character, Set<Character>> graph,
        Map<Character, Integer> state, StringBuilder order) {
        // Active node means cycle in current recursion path.
        if (state.get(node) == 1) {
            return false;
        }

        // Processed node already has fixed postorder position.
        if (state.get(node) == 2) {
            return true;
        }

        // Mark node as active before exploring outgoing rules.
        state.put(node, 1);

        // Visit every character forced after current character.
        for (char nextChar : graph.get(node)) {
            if (!dfs(nextChar, graph, state, order)) {
                return false;
            }
        }

        // Mark node as processed after all later characters.
        state.put(node, 2);
        order.append(node);
        return true;
    }

    // Return a valid alien character order or empty string for invalid data.
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> graph = new HashMap<>();
        Map<Character, Integer> state = new HashMap<>();

        // Create graph node for every character.
        for (String word : words) {
            for (char symbol : word.toCharArray()) {
                graph.putIfAbsent(symbol, new TreeSet<>());
                state.put(symbol, 0);
            }
        }

        // Build ordering rules from each adjacent pair.
        for (int wordIndex = 0; wordIndex + 1 < words.length; wordIndex++) {
            String first = words[wordIndex];
            String second = words[wordIndex + 1];
            int minLength = Math.min(first.length(), second.length());

            // Longer word before equal prefix creates invalid order.
            if (first.length() > second.length() && first.substring(0, minLength).equals(second)) {
                return "";
            }

            // First different character gives one directed rule.
            for (int pos = 0; pos < minLength; pos++) {
                if (first.charAt(pos) != second.charAt(pos)) {
                    graph.get(first.charAt(pos)).add(second.charAt(pos));
                    break;
                }
            }
        }

        StringBuilder order = new StringBuilder();

        // Start DFS from every unprocessed character.
        for (char node : state.keySet()) {
            if (state.get(node) == 0) {
                if (!dfs(node, graph, state, order)) {
                    return "";
                }
            }
        }

        // DFS postorder gives reverse topological order.
        return order.reverse().toString();
    }
}