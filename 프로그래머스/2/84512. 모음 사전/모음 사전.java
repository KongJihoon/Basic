class Solution {

    private static final String[] arr = {"A", "E", "I", "O", "U"};

    private int answer = 0;
    private int count = 0;

    public int solution(String word) {

        String cur = "";

        dfs(cur, word);

        return answer;
    }

    private void dfs(String cur, String word) {
        
        
        if (!cur.isEmpty()) {
            count++;
        }
        
        if (cur.equals(word)) {
            answer = count;
        }

        if (cur.length() == 5) {
            return;
        }


        for (int i = 0; i < arr.length; i++) {


            dfs(cur + arr[i], word);


        }

    }


}