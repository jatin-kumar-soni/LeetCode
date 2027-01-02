class Solution {
    int ans=-1;
    public int secondHighest(String s) {
      try{  
        return s.chars()
        .mapToObj(c -> (char)c)
        .filter(c -> Character.isDigit(c))
        .map(n -> n-'0')
        .sorted((a,b) -> b-a)
        .distinct()
        .limit(2)
        .skip(1)
        .findFirst()
        .get();
      }
      catch(Exception e)
      {
        ans=-1;
      }
      return ans;
    }
}