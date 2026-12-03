
class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        List<Integer>[] groups = new ArrayList[m];

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
            groups[i] = new ArrayList<>();
        }

        // Store items by group
        for (int i = 0; i < n; i++) {
            groups[group[i]].add(i);
        }

        // Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Sort groups
        List<Integer> sortedGroups =
            topo(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m)
            return new int[0];

        int[] ans = new int[n];
        int idx = 0;

        // Sort items inside each group
        for (int g : sortedGroups) {

            List<Integer> sortedItems =
                topoItems(groups[g], itemGraph, itemIndegree);

            if (sortedItems.size() != groups[g].size())
                return new int[0];

            for (int item : sortedItems)
                ans[idx++] = item;
        }

        return ans;
    }

    private List<Integer> topo(
        List<Integer>[] graph, int[] indegree, int size) {

        Queue<Integer> q = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            result.add(u);

            for (int v : graph[u]) {
                if (--indegree[v] == 0)
                    q.offer(v);
            }
        }

        return result;
    }

    private List<Integer> topoItems(
        List<Integer> items,
        List<Integer>[] graph,
        int[] indegree) {

        Queue<Integer> q = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();

        for (int item : items) {
            if (indegree[item] == 0)
                q.offer(item);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            result.add(u);

            for (int v : graph[u]) {
                if (--indegree[v] == 0)
                    q.offer(v);
            }
        }

        return result;
    }
}
