class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> s = new HashSet<>(); 
        int longest = 0; 
        for(int i : nums){
            s.add(i);
        }

        for(int i : nums){
            int cur = i;
            if(!s.contains(cur - 1)){
                int length = 1;
                cur++;
                while(s.contains(cur)){
                    cur++;
                    length++;
                }
            longest = Math.max(longest, length);
            }
        }
        
        return longest;
        
    }
}
