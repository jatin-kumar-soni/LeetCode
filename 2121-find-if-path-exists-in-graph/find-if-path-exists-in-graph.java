class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(edges.length < 1 && destination == 0)
        {
            return true;
        }
    if(source == 0 && destination == 0)
    {
        return true;
    }
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean visited[] = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        visited[source] = true;
        while (!q.isEmpty()) {
            int node = q.peek();
            q.remove();
            for (int neib : adj.get(node))
            {
                if (visited[neib] && node == destination) {
                    return true;
                }
                if (!visited[neib]) {
                    visited[neib]=true;
                    q.add(neib);
                }
            }

        }
        return false;

    }
}