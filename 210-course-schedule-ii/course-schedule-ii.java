class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
ArrayList<Integer>ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        int indegree[] = new int[numCourses];
        for (int i = 0; i < prerequisites.length; i++) {
            int u = prerequisites[i][1];
            int v = prerequisites[i][0];
            indegree[v]++;
            adj.get(u).add(v);
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        while (!q.isEmpty()) {
            int node = q.remove();
            numCourses--;
           ans.add(node);
            for (int neib : adj.get(node)) {
                indegree[neib]--;
                if (indegree[neib] == 0) {
                    q.add(neib);
                }
            }
        }
        int result[]=new int[ans.size()];
        for(int i=0;i<ans.size();i++)
        {
            result[i]=ans.get(i);
        }
        return numCourses == 0 ? result : new int[]{};
    }
}