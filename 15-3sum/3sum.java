class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
       List<List<Integer>>ans= new ArrayList<>();
       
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
            	
                int calc=nums[i]+nums[j]+nums[k];
                if(calc==0)
                {
                	
                    ans.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    while(j<k && nums[j]==nums[j+1])
                    {
                        j++;
                    }
                    while(k>j && nums[k]==nums[k-1])
                    {
                        k--;
                    }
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
  
       return ans;
    
        
    }
}