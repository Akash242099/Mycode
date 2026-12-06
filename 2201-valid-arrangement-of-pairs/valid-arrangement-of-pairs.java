
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] edge : pairs) {
            graph.computeIfAbsent(edge[0], k -> new ArrayDeque<>()).push(edge[1]);
            degree.put(edge[0], degree.getOrDefault(edge[0], 0) + 1);
            degree.put(edge[1], degree.getOrDefault(edge[1], 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degree.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        int[][] ans = new int[pairs.length][2];
        int idx = pairs.length - 1;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);

        int prev = -1;
        boolean flag = false;

        while (!st.isEmpty()) {
            int curr = st.peek();
            Deque<Integer> neighbors = graph.get(curr);

            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pop();
                st.push(next);
            } else {
                st.pop();
                if (flag) {
                    ans[idx--] = new int[]{curr, prev};
                }
                prev = curr;
                flag = true;
            }
        }

        return ans;
    }
}