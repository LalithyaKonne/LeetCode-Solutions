import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // Item graph: u -> v means u must come before v
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        // Group graph: g1 -> g2 means group g1 must come before group g2
        List<Set<Integer>> groupGraph = new ArrayList<>(totalGroups);
        int[] groupIndegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new HashSet<>());
        }

        for (int v = 0; v < n; v++) {
            for (int u : beforeItems.get(v)) {
                itemGraph.get(u).add(v);
                itemIndegree[v]++;

                int groupU = group[u];
                int groupV = group[v];
                if (groupU != groupV && groupGraph.get(groupU).add(groupV)) {
                    groupIndegree[groupV]++;
                }
            }
        }

        // Sort items globally, then bucket them by group to preserve intra-group order
        List<Integer> sortedItems = topoSort(n, itemGraph, itemIndegree);
        if (sortedItems.size() < n) {
            return new int[0];
        }

        List<List<Integer>> itemsInGroup = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            itemsInGroup.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            itemsInGroup.get(group[item]).add(item);
        }

        // Convert groupGraph sets to adjacency lists for topological sort
        List<List<Integer>> groupAdj = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupAdj.add(new ArrayList<>(groupGraph.get(g)));
        }

        List<Integer> sortedGroups = topoSort(totalGroups, groupAdj, groupIndegree);
        if (sortedGroups.size() < totalGroups) {
            return new int[0];
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            for (int item : itemsInGroup.get(g)) {
                result[idx++] = item;
            }
        }
        return result;
    }

    private List<Integer> topoSort(int nodes, List<List<Integer>> adj, int[] indegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < nodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(nodes);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : adj.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}