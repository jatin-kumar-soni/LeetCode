class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) 
    {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < prerequisites.length; i++) {
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];
            adj.get(u).add(v);
        }
        List<Boolean> ans = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            int u = queries[i][0];
            int v = queries[i][1];
            boolean visited[] = new boolean[numCourses];
            ans.add(dfs(adj, visited, u, v));
        }
    return ans;
    }

    

    public boolean dfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int node, int dest) {
        visited[node] = true;
        if (node == dest) {
            return true;
        }
        for (int neib : adj.get(node)) {
            if (!visited[neib]) {
                if (dfs(adj, visited, neib, dest)) {
                    return true;
                }
            }
        }
        return false;
    }
}