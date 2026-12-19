class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];


        for (int i = 0; i < prices.length; i++) {

            boolean flag = false;
            
            
            for (int j = i + 1; j < prices.length; j++) {
                
                if (prices[i] > prices[j]) {
                    flag = true;
                    answer[i] = j - i;
                    break;
                }
                
            }
            
            if (!flag) {
                answer[i] = prices.length - 1 - i;
            }
            
        }
        
        return answer;
    }
}