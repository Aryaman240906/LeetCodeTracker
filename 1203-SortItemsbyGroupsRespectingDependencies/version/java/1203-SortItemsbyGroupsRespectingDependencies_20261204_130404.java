// Last updated: 04/12/2026, 13:04:04
1import java.util.*;
2
3class Solution {
4    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
5        int groupCount = m;
6        for (int i = 0; i < n; i++) {
7            if (group[i] == -1) {
8                group[i] = groupCount++;
9            }
10        }
11
12        List<List<Integer>> itemGraph = new ArrayList<>(n);
13        for (int i = 0; i < n; i++) {
14            itemGraph.add(new ArrayList<>());
15        }
16        int[] itemInDegree = new int[n];
17
18        List<Set<Integer>> groupGraph = new ArrayList<>(groupCount);
19        for (int i = 0; i < groupCount; i++) {
20            groupGraph.add(new HashSet<>());
21        }
22        int[] groupInDegree = new int[groupCount];
23
24        for (int curr = 0; curr < n; curr++) {
25            int currGroup = group[curr];
26            for (int prev : beforeItems.get(curr)) {
27                // Item-level dependency: prev -> curr
28                itemGraph.get(prev).add(curr);
29                itemInDegree[curr]++;
30
31                // Group-level dependency: group[prev] -> group[curr]
32                int prevGroup = group[prev];
33                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
34                    groupInDegree[currGroup]++;
35                }
36            }
37        }
38
39        List<Integer> orderedGroups = topoSort(groupGraph, groupInDegree, groupCount);
40        if (orderedGroups.size() != groupCount) {
41            return new int[0];
42        }
43
44        List<List<Integer>> itemAdjAsList = new ArrayList<>(n);
45        for (int i = 0; i < n; i++) {
46            itemAdjAsList.add(itemGraph.get(i));
47        }
48        List<Integer> orderedItems = topoSort(itemAdjAsList, itemInDegree, n);
49        if (orderedItems.size() != n) {
50            return new int[0];
51        }
52
53        Map<Integer, List<Integer>> groupToItems = new HashMap<>(groupCount);
54        for (int g = 0; g < groupCount; g++) {
55            groupToItems.put(g, new ArrayList<>());
56        }
57        for (int item : orderedItems) {
58            groupToItems.get(group[item]).add(item);
59        }
60
61        int[] result = new int[n];
62        int idx = 0;
63        for (int g : orderedGroups) {
64            for (int item : groupToItems.get(g)) {
65                result[idx++] = item;
66            }
67        }
68        return result;
69    }
70
71    private <T extends Collection<Integer>> List<Integer> topoSort(
72            List<T> graph, int[] inDegree, int totalNodes) {
73        Queue<Integer> queue = new ArrayDeque<>();
74        for (int i = 0; i < totalNodes; i++) {
75            if (inDegree[i] == 0) {
76                queue.offer(i);
77            }
78        }
79
80        List<Integer> order = new ArrayList<>(totalNodes);
81        while (!queue.isEmpty()) {
82            int node = queue.poll();
83            order.add(node);
84            for (int next : graph.get(node)) {
85                inDegree[next]--;
86                if (inDegree[next] == 0) {
87                    queue.offer(next);
88                }
89            }
90        }
91        return order;
92    }
93}