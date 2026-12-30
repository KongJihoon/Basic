class Solution {

    private int max = 0;

    public int solution(int k, int[][] dungeons) {
        int answer = -1;

        boolean[] visited = new boolean[dungeons.length];


        dfs(k, dungeons, 0, visited);


        return max;

    }

    private void dfs(int k, int[][] dungeons, int count,boolean[] visited) {

        max = Math.max(count, max);


        for (int i = 0; i < dungeons.length; i++) {

            int minHealth = dungeons[i][0];
            int useHealth = dungeons[i][1];

            if (visited[i]) {
                continue;
            }
            
            if (k < minHealth) {
                continue;
            }
            

            visited[i] = true;
            int currHealth = k - useHealth;

            dfs(currHealth, dungeons, count + 1, visited);

            visited[i] = false;

        }


    }

}