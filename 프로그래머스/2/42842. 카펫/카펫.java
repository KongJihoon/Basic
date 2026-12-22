class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = {};
        
        int area = brown + yellow;

        int max = 0;
        int min = 0;
        
        for (int i = 3; i <= Math.sqrt(area); i++) {
            
            if (area % i == 0) {
                
                int w = area / i;
                
                if ((w - 2) * (i - 2) == yellow) {
                    max = Math.max(w, i);
                    min = Math.min(w, i);
                    break;
                }
                
            }
            
        }
        
        return new int[]{max, min};
    }
}