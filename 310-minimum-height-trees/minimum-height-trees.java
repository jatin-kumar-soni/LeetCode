class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer>ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        if(n==1)
        {
            ans.add(0);
            return ans;
        }
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        int degree[]=new int[n];
        for(int i=0;i<edges.length;i++)
        {
            int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(v);
               adj.get(v).add(u);
            degree[u]++;
            degree[v]++;
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<degree.length;i++)
        {
            if(degree[i] == 1)
            {
                q.add(i);
            }
        }
        int remaining=n;
        while(remaining>2)
        {
            int leaveCount=q.size();
            remaining-=leaveCount;
            for(int i=0;i<leaveCount;i++)
            {
                int leafs=q.remove();
                for(int neib : adj.get(leafs))
                {
                    degree[neib]--;
                    if(degree[neib ] ==1)
                    {
                        q.add(neib);
                    }
                }
            }
        }
        while(!q.isEmpty())
        {
            ans.add(q.remove());
        }
        return ans;
        
    }
}