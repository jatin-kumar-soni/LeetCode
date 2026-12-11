class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int prod = 1 ;
        int x = n ;
        while ( x > 0 ){
          int val = x % 10 ;
          prod = prod * val ;
          sum = sum + val ;
              x/= 10 ;
              
        }
     
         int res = prod - sum ;
         return res;
        
    }
}