class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int condition=nums.length/3;
        return Arrays.stream(nums)
        .boxed()
        .collect(Collectors.toList())
        .parallelStream()
        .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
        .entrySet().parallelStream()
        .filter(e -> e.getValue()>condition)
        .map(e -> e.getKey())
        .collect(Collectors.toList());
    }
}