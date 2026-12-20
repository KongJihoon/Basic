import java.io.*;
import java.util.*;

public class Main {

    private static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];

        boolean[] visited = new boolean[n];

        for (int i = 0; i < arr.length; i++) {

            arr[i] = i + 1;
        }

        permutation(arr, visited, n, m, 0);

        System.out.println(sb);

    }

    private static void permutation(int[] arr, boolean[] visited, int n, int r, int depth) {

        if (r == 0) {
            for (int i = 0; i < visited.length; i++) {

                if (visited[i]) {
                    sb.append(arr[i]).append(" ");
                }
            }
            sb.append("\n");

            return;
        }

        if (depth >= n) {
            return;
        }

        visited[depth] = true;

        permutation(arr, visited, n, r - 1, depth + 1);

        visited[depth] = false;

        permutation(arr, visited, n, r, depth + 1);

    }



}
