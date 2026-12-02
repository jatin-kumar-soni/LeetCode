class Solution {
    public int[] runningSum(int[] nums) {
        int pre=0;
        for(int i=0;i<nums.length;i++)
        {
            pre+=nums[i];
            nums[i]=pre;
        }
        return nums;
    }
}