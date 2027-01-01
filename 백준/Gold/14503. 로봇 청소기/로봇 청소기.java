import java.io.*;
import java.util.*;

public class Main {


    private static int[] dr = {-1, 0, 1, 0};
    private static int[] dc = {0, 1, 0, -1};


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        int[][] board = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int count = 0;

        while (true) {

            if (board[r][c] == 0) {
                board[r][c] = 2;
                count++;
            }

            boolean moved = false;

            for (int i = 0; i < 4; i++) {

                // 90도 회전
                d = (d + 3) % 4;

                int nr = r + dr[d];
                int nc = c + dc[d];

                if (board[nr][nc] == 0) {

                    r = nr;
                    c = nc;
                    moved = true;
                    break;
                }

            }
            if (moved) {
                continue;
            }

            int back = (d + 2) % 4;

            int nr = r + dr[back];
            int nc = c + dc[back];

            if (board[nr][nc] == 1) {
                break;
            }

            r = nr;
            c = nc;
        }

        System.out.println(count);



    }









}
