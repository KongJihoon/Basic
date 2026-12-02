class Solution {

    private static int[] dh = {0, 1, -1, 0};
    private static int[] dw = {1, 0, 0 ,-1};

    public static int solution(String[][] board, int h, int w) {
        int answer = 0;

        int n = board.length - 1;

        String cur = board[h][w];

        for (int i = 0; i < dh.length; i++) {

            int dx = h + dh[i];
            int dy = w + dw[i];

            if (dx < 0 || dx > n || dy < 0 || dy > n) {
                continue;
            }

            if (board[dx][dy].equals(cur)) {
                answer++;
            }

        }

        return answer;
    }

    public static void main(String[] args) {
        String[][] board = {{"blue", "red", "orange", "red"}, {"red", "red", "blue", "orange"}, {"blue", "orange", "red", "red"}, {"orange", "orange", "red", "blue"}};

        int h = 1;
        int w = 1;

        System.out.println(solution(board, h, w));
    }
}