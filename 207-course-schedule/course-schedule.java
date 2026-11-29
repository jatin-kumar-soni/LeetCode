class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++)
        {
            adj.add(new ArrayList<>());
        }
        int inDegree[]= new int[numCourses];
        for(int i=0;i<prerequisites.length;i++)
        {
            int u=prerequisites[i][0];
            int v=prerequisites[i][1];
            adj.get(v).add(u);
            inDegree[u]++;
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<numCourses;i++)
        {
            if(inDegree[i]==0)
            {
                q.add(i);
            }
        }
        int total=0;
        while(!q.isEmpty())
        {
            int node=q.peek();
                q.remove();
                numCourses--;
                for(int neib : adj.get(node))
                {
                    inDegree[neib]--;
                    if(inDegree[neib]==0)
                    {
                      //  inDegree[neib]=(neib+1)%2;
                        q.add(neib);
                    }
                }
            
        }
        
        System.out.println(numCourses);
        return numCourses == 0 ? true : false;
    }
}