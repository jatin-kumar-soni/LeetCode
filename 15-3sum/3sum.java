class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
       List<List<Integer>>ans= new ArrayList<>();
        HashSet<ArrayList<Integer>>set= new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            if(i>0 && nums[i]==nums[i-1])
            {
                continue;
            }
            int j=i+1;
            int k=nums.length-1;
            while(j<k)
            {
            	ArrayList<Integer>result = new ArrayList<>();
                int calc=nums[i]+nums[j]+nums[k];
                if(calc==0)
                {
                	result.add(nums[i]);result.add(nums[j]);result.add(nums[k]);
                    set.add(result);
                    j++;
                    k--;
                }
                else if(calc > 0)
                {
                    k--;
                }
                else{
                    j++;
                }

            }
        }
        int size=set.size();
       for(ArrayList<Integer> arr :set )
       {
    	   ans.add(arr);
       }
       System.out.println(ans);
       return ans;
    
        
    }
}