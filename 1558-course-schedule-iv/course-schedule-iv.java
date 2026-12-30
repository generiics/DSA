class Solution {
    public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {

        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        int[] in = new int[n];
        for(int[] it : prerequisites) {
            graph.get(it[0]).add(it[1]);
            in[it[1]]++;
        }

        return bfs(n, graph, in, queries);
    }

    public List<Boolean> bfs(int n, List<List<Integer>> graph, int[] in, int[][] queries) {
        Queue<Integer> q = new LinkedList<>();
        boolean[][] pre = new boolean[n][n];
        for(int i = 0; i < n; i++) {
            if(in[i] == 0) {
                q.add(i);
            }
        }
        while(!q.isEmpty()) {
            int cur = q.poll();
            for(int it : graph.get(cur)) {
                pre[cur][it] = true;

                for(int j = 0; j < n; j++) {
                    if(pre[j][cur]) {
                        pre[j][it] = true;
                    }
                }
                in[it]--;
                if(in[it] == 0) {
                    q.add(it);
                }
            }
        }
        List<Boolean> ans = new ArrayList<>();
        for(int[] it : queries) {
            ans.add(pre[it[0]][it[1]]);
        }
        return ans;
    }
}
