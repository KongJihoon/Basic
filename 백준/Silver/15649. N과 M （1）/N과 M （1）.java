import java.io.*;
import java.util.*;
import java.util.stream.IntStream;

public class Main {

    private static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        boolean[] visited = new boolean[n];
        int[] arr = IntStream.rangeClosed(1, n).toArray();
        int[] out = new int[m];

        permutation(arr, out, 0, n, m, visited);

        System.out.println(sb);
    }

    private static void permutation(int[] arr, int[] out, int depth, int n, int m, boolean[] visited) {

        if (depth == m) {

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
                permutation(arr, out,depth + 1, n, m, visited);
                visited[i] = false;

            }


        }

    }



}
