import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        boolean[] visited = new boolean[n];

        int[] arr = new int[n];
        int[] out = new int[m];

        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }

        permutation(arr, 0, n, m, out, visited);



    }

    public static void permutation(int[] arr, int depth, int n, int r, int[] out, boolean[] visited) {

        if (depth == r) {
            for (int i = 0; i < out.length; i++) {
                System.out.print(out[i] + " ");
            }
            System.out.println();
            return;
        }

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {
                visited[i] = true;
                out[depth] = arr[i];
                permutation(arr, depth + 1, n, r, out, visited);
                visited[i] = false;
            }
        }

    }

}
