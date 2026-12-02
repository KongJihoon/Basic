class Solution {
    public int solution(int[] mats, String[][] park) {

        int[][] dp = new int[park.length][park[0].length];

        int maxSize = 0;

        for (int i = 0; i < park.length; i++) {

            for (int j = 0; j < park[i].length; j++) {

                if (!park[i][j].equals("-1")) {
                    continue;
                }

                if (i == 0 || j == 0) {
                    dp[i][j] = 1;
                } else {

                    dp[i][j] = Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1])) + 1;

                }

                maxSize = Math.max(maxSize, dp[i][j]);
            }
        }
        
        int answer = -1;

        for (int i = 0; i < mats.length; i++) {

            if (maxSize < mats[i]) {
                continue;
            }

            answer = Math.max(answer, mats[i]);
        }


        return answer;
    }
}