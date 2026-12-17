class Solution {
    public int longestArithmetic(int[] nums) {

        int result=3;
        int n=nums.length;
        int len=2;
    for(int i=2;i<n;i++)
    {
            if(nums[i]-nums[i-1] ==nums[i-1]-nums[i-2])
            {
                len++;
            }
            else{
            
                 result=Math.max(result,Math.min(n,len+1));
                     len=2;
            }
    }
     result=Math.max(result,Math.min(n,len+1));
   

        for(int i=1;i+1<n;i++)
        {
            int gap=nums[i+1]-nums[i-1];
            if(gap%2!=0)
            {
                continue;
            }
            int d=gap/2;
           
            if(nums[i-1]+d==nums[i] )
            {
                continue;
            }
             int left=1;
           
            for(int j=i-1;j>=1&&nums[j]-nums[j-1]==d;j--)
            {
                left++;
            }
             int right=1;
            for(int j=i+1;j+1<n&&nums[j+1]-nums[j]==d;j++)
            {
                right++;
            }
        result=Math.max(result,(left+1+right));

        }
        return result;
        
    }
}