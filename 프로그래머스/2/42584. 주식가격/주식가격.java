class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];


        for (int i = 0; i < prices.length; i++) {

            boolean flag = true;
            
            for (int j = i + 1; j < prices.length; j++) {
                
                if (prices[i] > prices[j]) {
                    answer[i] = j - i;
                    flag = false;
                    break;
                }
            }
            
            if (flag) {
                answer[i] = prices.length - 1 -i;
            }
        }
        
        return answer;
    }
}