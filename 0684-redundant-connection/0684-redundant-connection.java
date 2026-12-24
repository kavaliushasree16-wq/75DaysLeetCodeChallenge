class Solution {

    int[] parent;

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;
        parent = new int[n + 1];

        // Initially, every node is its own parent
        for(int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        for(int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            int p1 = find(u);
            int p2 = find(v);

            // Already connected = cycle
            if(p1 == p2) {
                return edge;
            }

            // Connect both groups
            parent[p1] = p2;
        }

        return new int[0];
    }

    public int find(int x) {

        if(parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }
}