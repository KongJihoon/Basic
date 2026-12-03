class Solution {
    public int solution(int n, int w, int num) {
        int answer = 0;

        int height = 0;

        if (n % w != 0) {
            height = n / w + 1;
        } else {
            height = n / w;
        }

        int[][] boxes = new int[height][w];

        int targetRow = 0;
        int targetCol = 0;

        for (int i = 1; i <= n; i++) {

            int row = (i - 1) / w;
            int col = (i - 1) % w;

            if (row % 2 != 0) {
                col = w - 1 - col;
            }

            boxes[row][col] = i;

        }

        for (int i = 0; i < boxes.length; i++) {

            boolean isFind = false;

            for (int j = 0; j < boxes[i].length; j++) {

                if (boxes[i][j] == num) {
                    targetRow = i;
                    targetCol = j;
                    isFind = true;
                }

            }

            if (isFind) {
                break;
            }
        }

        for (int i = targetRow; i < height; i++) {

            if (boxes[i][targetCol] != 0) {
                answer++;
            }
            
        }



        return answer;
    }
}