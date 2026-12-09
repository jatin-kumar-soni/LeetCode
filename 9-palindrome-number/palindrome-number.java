class Solution {
    public boolean isPalindrome(int x) {
        int n=0;
        if(x<0)
        {
            return false;
        }   
        return rev(x) == x ? true : false;

        
    }
    int rev(int x)
    {
        int rev=0;
        while(x>0)
        {
            int lastDigit=x%10;
            rev=rev*10+lastDigit;
            x/=10;
        }
        return rev;
    }
}