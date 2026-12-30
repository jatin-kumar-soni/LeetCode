class Solution {
    public String kthDistinct(String[] arr, int k) {
       Map<String,Integer>map = new LinkedHashMap<>();
        String ans="";
        boolean check = true;
        for(int i=0;i<arr.length;i++)
        {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
         List<String> collect = map.entrySet().parallelStream()
	        .filter(m -> m.getValue() ==1 )
	        .map(s -> s.getKey())
	        .collect(Collectors.toList());

            int size = collect.size();
            if(size == arr.length)
            {
                return collect.get(k-1);
            }
            if(size >=k)
            {
                return collect.get(k-1);
            }

       return "";
      
        
    }
}