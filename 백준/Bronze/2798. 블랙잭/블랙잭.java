import java.io.*;
import java.util.*;
import java.util.stream.IntStream;

public class Main {

    private static StringBuilder sb = new StringBuilder();

    private static int max = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] nums = new int[n];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {

            nums[i] = Integer.parseInt(st.nextToken());
        }

        boolean[] visited = new boolean[n];

        dfs(visited, m, nums, 0, 0);

        System.out.println(max);

    }

    private static void dfs(boolean[] visited, int m, int[] nums, int depth, int sum) {

        if (sum > m) {
            return;
        }

        if (depth == 3) {
            max = Math.max(max, sum);
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (visited[i]) {
                continue;
            }

            visited[i] = true;

            int next = sum + nums[i];

            dfs(visited, m, nums, depth + 1, next);

            visited[i] = false;


        }

    }


}
