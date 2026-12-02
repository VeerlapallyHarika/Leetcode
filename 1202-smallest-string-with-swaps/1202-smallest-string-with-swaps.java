class Solution {
    private int[] parent;
    private int[] rank;

    private int find(int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent[i]);
    }

    private void union(int i, int j) {
        int pa = find(i);
        int pb = find(j);
        if (pa != pb) {
            if (rank[pa] < rank[pb]) {
                parent[pa] = pb;
            } else if (rank[pa] > rank[pb]) {
                parent[pb] = pa;
            } else {
                parent[pb] = pa;
                rank[pa]++;
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> comps = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            comps.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] res = new char[n];
        for (List<Integer> indices : comps.values()) {
            List<Character> chars = new ArrayList<>();
            for (int idx : indices) {
                chars.add(s.charAt(idx));
            }
            Collections.sort(chars);

            for (int k = 0; k < indices.size(); k++) {
                res[indices.get(k)] = chars.get(k);
            }
        }

        return new String(res);
    }
}