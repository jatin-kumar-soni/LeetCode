class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int prod = 1 ;
       
        while ( n > 0 ){
          int val = n % 10 ;
          prod = prod * val ;
          sum = sum + val ;
              n/= 10 ;
              
        }
     
         int res = prod - sum ;
         return res;
        
    }
}