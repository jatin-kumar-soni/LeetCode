class Solution {
    public int addDigits(int num) {
       
        while(num > 9)
        {
            num=calc(num);
        }
        return num;
        
    }
    int calc(int n)
    {
        int total=0;
        while(n>0)
        {
            int lastDigit=n%10;
            total+=lastDigit;
            n=n/10;
        }
        return total;
    }
}