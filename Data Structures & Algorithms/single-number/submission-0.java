class Solution {
    public int singleNumber(int[] nums) {
       Set<Integer> s = new HashSet<>();
       for(int i : nums){
            if(s.contains(i)){
                s.remove(i);
                continue;
            }
            else{ 
                s.add(i);
            }
       }
       System.out.println(s.size());
        List<Integer> result = new ArrayList<>(s);
        
       return result.get(0);
    }
}
