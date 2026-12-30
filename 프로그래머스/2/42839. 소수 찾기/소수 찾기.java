import java.util.HashSet;
import java.util.Set;

class Solution {

    private Set<Integer> set = new HashSet<>();

    public int solution(String numbers) {
        int answer = 0;


        boolean[] visited = new boolean[numbers.length()];

        dfs(numbers, "", visited);

        for (int num : set) {

            if (isPrime(num)) {
                answer++;
            }

        }

        return answer;
    }


    private void dfs(String word, String curr, boolean[] visited) {

        if (!curr.isEmpty()) {
            set.add(Integer.parseInt(curr));
        }

        for (int i = 0; i < word.length(); i++) {

            if (!visited[i]) {
                
                visited[i] = true;
                
                char c = word.charAt(i);
                
                String next = curr + c;
                
                dfs(word, next, visited);
                
                visited[i] = false;
                
            }

        }
    }

    private boolean isPrime(int num) {

        if (num < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {

            if (num % i == 0) {
                return false;
            }

        }


        return true;
    }

}