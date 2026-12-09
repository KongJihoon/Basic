class Solution {
    public int solution(int[][] signals) {

        int limit = 1;

        for (int[] signal : signals) {
            int period = signal[0] + signal[1] + signal[2];

            limit = lcm(limit, period);
        }

        for (int i = 1; i <= limit; i++) {
            
            boolean allYellow = true;
            
            for (int[] signal : signals) {

                int green = signal[0];
                int yellow = signal[1];
                int red = signal[2];
                
                int period = green + yellow + red;
                
                int cur = (i - 1) % period;
                
                if (cur < green || cur >= green + yellow) {
                    allYellow = false;
                    break;
                }
                
            }
            
            if (allYellow) {
                return i;
            }
            
            
        }



        return -1;
    }


    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    private int lcm(int a, int b) {

        return a * b / gcd(a, b);
    }
}