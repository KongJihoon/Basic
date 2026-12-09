import java.util.HashSet;
import java.util.Set;

class Solution {
    public int solution(String message, int[][] spoiler_ranges) {
        int answer = 0;

        Set<String> spoilerWords = new HashSet<>();
        
        Set<String> normalWords = new HashSet<>();
        
        int idx = 0;
        
        while (idx < message.length()) {
            
            boolean isSpoiler = false;
            
            int start = idx;
            
            while (idx < message.length() && message.charAt(idx) != ' ') {
                idx++;
            }
            
            int end = idx - 1;
            
            String word = message.substring(start, idx);
            
            for (int[] spoiler : spoiler_ranges) {
                
                int spoilerStart = spoiler[0];
                int spoilerEnd = spoiler[1];
                
                if (Math.max(start, spoilerStart) <= Math.min(end, spoilerEnd)) {
                    isSpoiler = true;
                    spoilerWords.add(word);
                    break;
                }
                
            }
            
            if (!isSpoiler) {
                normalWords.add(word);
            }
            
            if (idx < message.length()) {
                idx++;
            }
        }
        
        for (String spoilerWord : spoilerWords) {
            
            if (!normalWords.contains(spoilerWord)) {
                answer++;
            }
            
        }
        
        return answer;
    }
}