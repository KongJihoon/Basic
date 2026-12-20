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
        int[] out = new int[m];

        boolean[] visited = new boolean[n];

        for (int i = 0; i < arr.length; i++) {

            arr[i] = i + 1;
        }

        permutation(arr, out, visited, n, m, 0);

        System.out.println(sb);
    }

    private static void permutation(int[] arr, int[] out, boolean[] visited, int n, int r, int depth) {

        if (depth == r) {

            for (int i = 0; i < out.length; i++) {

                sb.append(out[i]).append(" ");

            }
            sb.append("\n");

            return;
        }

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {
                visited[i] = true;
                out[depth] = arr[i];

                permutation(arr, out, visited, n, r, depth + 1);

                visited[i] = false;
            }

        }


    }



}
