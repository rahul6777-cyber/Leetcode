class Solution {
    int[] p, sz;

    int find(int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p = new int[n];
        sz = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = i;
            sz[i] = 1;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            if (u == v) {
                ans[i] = true;
                continue;
            }

            boolean ok = true;

            for (int[] r : restrictions) {
                int a = find(r[0]);
                int b = find(r[1]);

                if ((a == u && b == v) || (a == v && b == u)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                if (sz[u] < sz[v]) {
                    int t = u;
                    u = v;
                    v = t;
                }

                p[v] = u;
                sz[u] += sz[v];
                ans[i] = true;
            }
        }

        return ans;
    }
}