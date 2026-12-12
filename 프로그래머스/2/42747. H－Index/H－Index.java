import java.util.Arrays;

class Solution {
    public int solution(int[] citations) {

        Arrays.sort(citations);

        for (int i = 0; i < citations.length; i++) {
            
            int cur = citations[i];
            int h = citations.length - i;
            
            if (cur >= h) {
                return h;
            }
            
        }
        
        return 0;
    }
}