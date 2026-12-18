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

        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }

        combination(arr, 0, n, m, visited);

    }

    public static void combination(int[] arr, int depth, int n, int r,  boolean[] visited) {

        if (r == 0) {

            for (int i = 0; i < arr.length; i++) {

                if (visited[i]) {
                    System.out.print(arr[i] + " ");
                }
            }
            System.out.println();
            return;
        }

        if (depth == n || n - depth < r) {
            return;
        }

        visited[depth] = true;
        combination(arr, depth + 1, n, r - 1, visited);

        visited[depth] = false;
        combination(arr, depth + 1, n, r, visited);
    }

}
