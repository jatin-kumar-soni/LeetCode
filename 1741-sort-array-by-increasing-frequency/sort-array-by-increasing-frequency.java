import java.util.*;
class Solution {
    public int[] frequencySort(int[] nums) {
        return Arrays.stream(nums)
        .boxed()
        .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
        .entrySet().parallelStream()
        .sorted((a,b) -> {
            int val = Long.compare(a.getValue(),b.getValue());
            if(val == 0)
            {
                return Integer.compare(b.getKey(),a.getKey());
            }
            return val;
        })
        .flatMap(e-> Collections.nCopies(
           e.getValue().intValue(),e.getKey()).stream()
        )
        .mapToInt(e -> e)
        .toArray();
    }
}