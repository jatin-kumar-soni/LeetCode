class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
           if(source == destination)
            {
                return true;
            }
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        boolean visited[]=new boolean[n];
        for(int i=0;i<edges.length;i++)
        {
            int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
         dfs(adj,visited,source);
         return visited[destination];
    }
    public void  dfs(ArrayList<ArrayList<Integer>>adj, boolean visited[],int node)
    {
        visited[node]=true;
         
        for(int neib : adj.get(node))
        {
            if(!visited[neib])
            {
               dfs(adj,visited,neib);
              
            }
        }
       
    }
}