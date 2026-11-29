class Solution {


class UnionFind {
    int[] parent;
    int[] size;

    UnionFind(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) return false;

        if (size[rootX] < size[rootY]) {
            int temp = rootX;
            rootX = rootY;
            rootY = temp;
        }

        parent[rootY] = rootX;
        size[rootX] += size[rootY];

        return true;
    }
}
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int x = uf.find(u);
            int y = uf.find(v);

            if (x == y) {
                ans[i] = true;
                continue;
            }

            boolean canMerge = true;

            for (int[] restriction : restrictions) {
                int a = restriction[0];
                int b = restriction[1];

                int rootA = uf.find(a);
                int rootB = uf.find(b);

                if ((x == rootA && y == rootB) ||
                    (x == rootB && y == rootA)) {
                    canMerge = false;
                    break;
                }
            }

            ans[i] = canMerge;

            if (canMerge) {
                uf.union(x, y);
            }
        }

        return ans;
    }
}
