class Solution {
    public int solution(int n, int w, int num) {
        int answer = 0;
        
        int h = 0;
        
        if (n % w != 0) {
            h = n / w + 1;
        } else {
            h = n / w;
        }
        
        int targetRow = 0;
        int targetCol = 0;

        int[][] boxes = new int[h][w];

        for (int i = 1; i <= n; i++) {
            
            int row = (i - 1) / w;
            
            int col = (i - 1) % w;
            
            if (row % 2 != 0) {
                col = w - 1 - col;
            }
            
            boxes[row][col] = i;
            
            if (i == num) {
                targetRow = row;
                targetCol = col;
            }
        }

        for (int i = targetRow; i < h; i++) {
            
            if (boxes[i][targetCol] != 0) {
                answer++;
            }
            
        }
        
        return answer;
    }
}