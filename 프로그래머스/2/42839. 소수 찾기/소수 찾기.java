import java.util.HashSet;
import java.util.Set;

class Solution {
    public int solution(String numbers) {
        int answer = 0;

        boolean[] visited = new boolean[numbers.length()];

        Set<Integer> set = new HashSet<>();
        
        String curr = "";
        
        dfs(numbers, curr, set, visited);

        
        for (int num : set) {
            
            if (isPrime(num)) {
                answer++;
            }
        }

        return answer;
    }

    private void dfs(String numbers, String curr, Set<Integer> set, boolean[] visited) {
        
        if (!curr.isEmpty()) {
            set.add(Integer.parseInt(curr));
        }


        for (int i = 0; i < numbers.length(); i++) {
            
            if (visited[i]) {
                continue;
            }
            
            char c = numbers.charAt(i);
            
            String next = curr + c;
            
            visited[i] = true;
            
            dfs(numbers, next, set, visited);
            
            visited[i] = false;
            
        }
    }
    
    private boolean isPrime(int number) {
        
        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            
            if (number % i == 0) {
                return false;
            }
            
        }
        
        return true;
    }
}