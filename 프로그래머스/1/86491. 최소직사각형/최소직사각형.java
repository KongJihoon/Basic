class Solution {
    public int solution(int[][] sizes) {
        int answer = 0;

        int maxWidth = Integer.MIN_VALUE;
        int maxHeight = Integer.MIN_VALUE;


        for (int i = 0; i < sizes.length; i++) {

            int width = sizes[i][0];
            int height = sizes[i][1];

            int max = Math.max(width, height);
            int min = Math.min(width, height);

            maxWidth = Math.max(max, maxWidth);
            maxHeight = Math.max(min, maxHeight);

        }


        return maxHeight * maxWidth;
    }
}