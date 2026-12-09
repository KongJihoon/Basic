import java.util.HashSet;

class Solution {
    public int solution(int[] nums) {
        
        int limit = nums.length / 2;

        HashSet<Integer> set = new HashSet<>();
        
        for (int num : nums) {
            
            if (set.contains(num)) {
                continue;
            }
            
            set.add(num);
            
            if (set.size() == limit) {
                break;
            }
            
        }
        
        return set.size();
    }
}