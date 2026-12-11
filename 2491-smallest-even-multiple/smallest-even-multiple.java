class Solution {
    public int smallestEvenMultiple(int n) {
     
        int p=n;
           if(p%2==0)
        {
            return p;
        }
       if(n%2!=0)
       {
        p=n*2;
       }
       if(p%2==0 && p%n==0)
       {
        return p;
       }
       return 0;
    }
}