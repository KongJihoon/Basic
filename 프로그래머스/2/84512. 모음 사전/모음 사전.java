class Solution {
    
    private String[] words = {"A", "E", "I", "O", "U"};
    
    private int count = 0;
    private int answer = 0;
    
    public int solution(String word) {
        
        dfs(word, "");
        
        return answer;
    }
    
    
    private void dfs(String word, String curr) {
        
        if (!curr.isEmpty()) {
            count++;
        }
        
        if (curr.equals(word)) {
            answer = count;
            return;
        }
        
        if (curr.length() == words.length) {
            return;
        }

        for (int i = 0; i < words.length; i++) {
            
            
            dfs(word, curr + words[i]);
            
        }
        
        
    }
    
}