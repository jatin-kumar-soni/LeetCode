class Solution {
    public int mostFrequentEven(int[] nums) {
        TreeMap<Integer,Integer>map=new TreeMap<>();
           int countEven=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2 ==0)
            {
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
                countEven++;
            }
        }
        int max=0;
        int ele=-1;
     
        int count=0;
        for(int keys : map.keySet())
        {
            if(max < map.get(keys))
            {
                max=map.get(keys);
                ele=keys;
            }
            
            if(1 == map.get(keys))
            {
                count++;
            }
        }
        
       if(count == countEven)
       {
        for(int key : map.keySet())
        {
            return key;
        }
       }
        return ele;
    }
}