class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int max=0;
        int ele=0;
       for(int keys : map.keySet())
       {
            if(map.get(keys) > max)
            {
                max=map.get(keys);
                ele=keys;
            }
       }
        return ele;
    }
}