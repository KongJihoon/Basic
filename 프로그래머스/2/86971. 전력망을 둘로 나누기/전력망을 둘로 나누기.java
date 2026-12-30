import java.util.ArrayList;
import java.util.List;

class Solution {

    List<List<Integer>> list = new ArrayList<>();


    public int solution(int n, int[][] wires) {
        int answer = n;


        for (int i = 0; i <= n; i++) {

            list.add(new ArrayList<>());

        }

        for (int i = 0; i < wires.length; i++) {

            int wireA = wires[i][0];
            int wireB = wires[i][1];

            list.get(wireA).add(wireB);
            list.get(wireB).add(wireA);

        }


        for (int[] wire : wires) {
            int cutA = wire[0];
            int cutB = wire[1];

            boolean[] visited = new boolean[n + 1];

            int count = dfs(1, cutA, cutB, visited);

            int other = n - count;

            int diff = Math.abs(count - other);

            answer = Math.min(diff, answer);
        }


        return answer;
    }

    private int dfs(int curr, int cutA, int cutB, boolean[] visited) {

        int count = 1;

        visited[curr] = true;

        for (int next : list.get(curr)) {

            if ((curr == cutA && cutB == next) || (curr == cutB && cutA == next)) {
                continue;
            }

            if (!visited[next]) {
                count += dfs(next, cutA, cutB, visited);
            }

        }


        return count;
    }
}