class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean arr[]=new boolean[101];
        for(int i=0;i<bulbs.size();i++)
        {
            if(arr[bulbs.get(i)])
            {
                arr[bulbs.get(i)]=false;
            }
            else if(arr[bulbs.get(i)] == false)
            {
                 arr[bulbs.get(i)]=true;
            }
        }
        List<Integer>ans=new ArrayList<>();
        for(int i=0;i<101;i++)
        {
            if(arr[i]==true)
            {
                ans.add(i);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}