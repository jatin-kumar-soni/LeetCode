class Solution {
    public int findCenter(int[][] edges) {
       ArrayList<ArrayList<Integer>>adj= new ArrayList<>();
       int counter[]= new int[edges.length+1];
       for(int i=0;i<edges.length+1;i++)
       {
        adj.add(new ArrayList<>());
       }
       for(int i=0;i<edges.length;i++)
       {
        int u=edges[i][0]-1;
        int v=edges[i][1]-1;
        adj.get(u).add(v);
        adj.get(v).add(u);
        counter[v]++;
       }
      
       int max=0;
       int ele=-1;
       for(int i=0;i<counter.length;i++)
       {
            if(counter[i] > max)
            {
                max=counter[i];
                ele =i;
            }
       }
       return ele+1;
        
    }
}