class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        boolean[]visited=new boolean[rooms.size()];
        Queue<Integer>q=new LinkedList<>();
        q.add(0);
        visited[0]=true;
        while(!q.isEmpty())
        {
            int node=q.peek();
            q.remove();
            for(int neib : rooms.get(node))
            {
                if(node == neib)
                {
                    continue;
                }
                if(!visited[neib])
                {
                    visited[neib]=true;
                    q.add(neib);
                }
            }
        }
        for(int i=0;i<visited.length;i++)
        {
            if(visited[i]==false)
            {
                return false;
            }
        }
        return true;
        
    }
}