import java.util.*;
import java.util.stream.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        return Arrays.stream(nums)
        .boxed()
        .collect(Collectors.toList())
        .parallelStream()
        .collect(Collectors.groupingBy(n -> n,Collectors.counting()))
        .entrySet()
        .parallelStream()
        .sorted((a,b)->Long.compare(b.getValue(),a.getValue()))
        .limit(k)
        .map(e -> e.getKey())
        .mapToInt(i -> i)
        .toArray();

    }
}