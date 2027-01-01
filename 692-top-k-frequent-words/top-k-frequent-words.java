import java.util.*;
import java.util.stream.*;
class Solution {
    public List<String> topKFrequent(String[] words, int k) {
         return Arrays.stream(words)
           
        .collect(Collectors.toList())
        .parallelStream()
        .collect(Collectors.groupingBy(e -> e,Collectors.counting()))
        .entrySet()
        .parallelStream()
        .sorted((a,b) -> {
            int val = Long.compare(b.getValue(),a.getValue());
            if(val == 0)
            {
                return a.getKey().compareTo(b.getKey());
            }
            return val;
        })
        .map(e -> e.getKey())
        .limit(k)
        .collect(Collectors.toList());
        
    }
}