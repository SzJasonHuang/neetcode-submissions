class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> s = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(s.keySet().contains(nums[i])){
                int index = s.get(nums[i]);
                int diff = Math.abs(index - i);
                if(diff <= k) return true;
            }
            s.put(nums[i], i);
            
        }
        return false; 
    }
}