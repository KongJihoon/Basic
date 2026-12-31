import java.io.*;
import java.util.*;

public class Main {

    private static int min = 64;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        char[][] board = new char[n][m];

        for (int i = 0; i < board.length; i++) {


            board[i] = br.readLine().toCharArray();

        }

        for (int i = 0; i <= n - 8; i++) {

            for (int j = 0; j <= m - 8; j++) {

                check(board, i, j);

            }
        }


        System.out.println(min);
    }

    private static void check(char[][] board, int row, int col) {

        int countW = 0;
        int countB = 0;

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {

                char curr = board[row + i][col + j];


                if ((i + j) % 2 == 0) {

                    if (curr != 'W') {
                        countW++;
                    }

                    if (curr != 'B') {
                        countB++;
                    }

                } else {

                    if (curr != 'B') {
                        countW++;
                    }

                    if (curr != 'W') {
                        countB++;
                    }

                }
            }
        }

        min = Math.min(min, Math.min(countB, countW));


    }



}
