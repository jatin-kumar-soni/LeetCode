class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i=1;i<=nums.length-1;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(nums[i]+nums[j] == target)
                {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}