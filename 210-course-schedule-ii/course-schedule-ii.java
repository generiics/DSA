class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] in = new int[numCourses];
        for(int[] it : prerequisites) {
            graph.get(it[1]).add(it[0]);
            in[it[0]]++;
        }
        return bfs(numCourses, graph, in);
    }

    public int[] bfs(int n, List<List<Integer>> graph, int[] in) {
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            if(in[i] == 0) {
                q.add(i);
            }
        }
        int[] ans = new int[n];
        int count = 0;

        while(!q.isEmpty()) {
            int cur = q.poll();
            ans[count] = cur;
            count++;
            for(int it : graph.get(cur)) {
                in[it]--;
                if(in[it] == 0) {
                    q.add(it);
                }
            }
        }
        if(count != n) {
            return new int[0];
        }
        return ans;
    }
}
