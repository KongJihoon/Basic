import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

class Solution {
    
    private int max = 0;

    public int solution(int k, int[][] dungeons) {
        int answer = -1;


        boolean[] visited = new boolean[dungeons.length];


        dfs(k, visited, dungeons, 0);
        


        return max;
    }

    private void dfs(int k, boolean[] visited, int[][] dungeons, int count) {
        
        max = Math.max(max, count);

        for (int i = 0; i < dungeons.length; i++) {
            
            if (visited[i] || k < dungeons[i][0]) {
                continue;
            }
            
            visited[i] = true;
            
            dfs(k - dungeons[i][1], visited, dungeons, count + 1);
            
            visited[i] = false;
            
        }
        
        
    }


}


