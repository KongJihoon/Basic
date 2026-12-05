class Solution {
    public int solution(int[][] signals) {
        int answer = -1;

        int limit = 1;

        for (int[] signal : signals) {

            limit *= signal[0] + signal[1] + signal[2];
        }

        for (int i = 1; i <= limit; i++) {

            boolean allYellow = true;


            for (int[] signal : signals) {

                int green = signal[0];
                int yellow = signal[1];
                int red = signal[2];

                int period = green + yellow + red;
                int curr = (i - 1) % period;

                if (curr < green || curr >= green + yellow) {
                    allYellow = false;
                    break;
                }

            }
            
            if (allYellow) {
                return i;
            }


        }

        return answer;
    }
}