class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer>set=new HashSet<>();

        while(n>0)
        {
            if(set.contains(n))
            {
                return false;
            }
            if(n == 1)
            {
                return true;
            }
            set.add(n);
            n=happy(n);
        }
        return false;

    }
    int happy(int n)
    {
        int total=0;
        while(n>0)
        {
            int lastDigit=n%10;
            int sq=lastDigit*lastDigit;
            total+=sq;
            n=n/10;
        }
        return total;
    }
}