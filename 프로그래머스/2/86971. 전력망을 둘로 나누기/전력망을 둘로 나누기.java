import java.util.ArrayList;
import java.util.List;

class Solution {
    
    
    
    public int solution(int n, int[][] wires) {
        int answer = n;
        
        
        List<List<Integer>> network = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            network.add(new ArrayList<>());
        }
        
        for (int[] wire : wires) {
            
            int wireA = wire[0];
            int wireB = wire[1];

            network.get(wireA).add(wireB);
            network.get(wireB).add(wireA);
        }
        
        
        for (int[] wire : wires) {
            
            int cutA = wire[0];
            int cutB = wire[1];
            
            boolean[] visited = new boolean[n + 1];
            
            int count = dfs(cutA, cutA, cutB, visited, network);
            
            int other = n - count;
            
            int diff = Math.abs(other - count);
            
            answer = Math.min(answer, diff);
            
        }
        
        
        return answer;
    }

    private int dfs(int curr, int cutA, int cutB, boolean[] visited, List<List<Integer>> network) {
    
        int count = 1;
        visited[curr] = true;
    
        for (int next : network.get(curr)) {
            
            if ((curr == cutA && next == cutB) || (curr == cutB && next == cutA)) {
                continue;
            }
            
            if (!visited[next]) {
                visited[next] = true;
                count += dfs(next, cutA, cutB, visited, network);
            }
            
        }
        
        
        return count;
    }
}