class Solution {
    public int removeDuplicates(int[] nums) {
        TreeMap<Integer,Integer>map=new TreeMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        HashSet<TreeMap<Integer,Integer>>set=new HashSet<>();
        set.add(map);
        int arr[]=new int[map.size()];
        int i=0;
         Iterator<TreeMap<Integer,Integer>> itr=set.iterator();
         while(itr.hasNext())
         {
            TreeMap<Integer,Integer>mp=itr.next();
            for(int  m : mp.keySet())
            {
                nums[i]=m;
                i++;
            }
         }
         return i;

        
    }
}