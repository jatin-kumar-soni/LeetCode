class Solution {
    public int reverse(int x) {
        int n=x;
        int rev=0;
    if(n<0)
    {
        n=0-n;
    }
        while(n>0)
        {
            int lastDigit=n%10;
            if(rev > Integer.MAX_VALUE /10 || rev == Integer.MAX_VALUE/10 && lastDigit>7)
            {
                return 0;
            }
            if(rev < Integer.MIN_VALUE/10 || rev == Integer.MIN_VALUE/10 && lastDigit>8)
            {
                return 0;
            }
            rev=rev*10+lastDigit;
            n=n/10;
        }
        
        return x>0 ? rev : 0-rev;
    }
}