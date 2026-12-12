class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer>safeNodes=new ArrayList<>();
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();
        for(int i=0;i<graph.length;i++)
        {
            adj.add(new ArrayList<>());
        }
        int indegree[]=new int[graph.length];
          for(int i=0;i<graph.length;i++)
        {
        	for(int neib : graph[i])
        	{
        		adj.get(neib).add(i);
        		indegree[i]++;
        	}
        }
        Queue<Integer>q=new LinkedList<>();
        
        for(int i=0;i<indegree.length;i++)
        {
            if(indegree[i]==0)
            {
                q.add(i);
            }
        }

        while(!q.isEmpty())
        {
            int node=q.remove();
            safeNodes.add(node);
            for(int neib : adj.get(node))
            {
                indegree[neib]--;
                if(indegree[neib] == 0)
                {
                    q.add(neib);
                }
            }
        }
        Collections.sort(safeNodes);
        return safeNodes;

    }
}