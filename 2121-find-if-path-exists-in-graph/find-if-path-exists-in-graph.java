class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        // if(n)
        boolean visited[]=new boolean[n];
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++)
        {
            int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);

        }
     
                dfs(adj,visited,source,destination);
         
        // for(int i=0;i<visited.length;i++)
        // {
        //     if(visited[i]==false)
        //     {
        //         return false;
        //     }
        // }
     return visited[destination];
        
    }
    void dfs( ArrayList<ArrayList<Integer>>adj,boolean visited[],int node,int destination)
    {
        visited[node]=true;
        if(node == destination )
        {
            return;
        }
        for(int neib : adj.get(node))
        {
            // if(neib == node)
            // {
            //     continue;
            // }
            if(!visited[neib])
            {
                dfs(adj,visited,neib,destination);
            }

        }
    }
}