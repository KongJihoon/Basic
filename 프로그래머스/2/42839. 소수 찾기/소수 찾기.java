import java.util.HashSet;
import java.util.Set;

class Solution {

    Set<Integer> set = new HashSet<>();

    public int solution(String numbers) {
        int answer = 0;

        char[] arr = numbers.toCharArray();

        boolean[] visited = new boolean[arr.length];

        dfs(arr, visited, "");
        
        for (int n : set) {
            
            if (isPrime(n)) {
                answer++;
            }
            
        }


        return answer;
    }

    private void dfs(char[] arr, boolean[] visited, String curr) {

        if (!curr.isEmpty()) {
            set.add(Integer.parseInt(curr));
        }


        for (int i = 0; i < arr.length; i++) {


            if (visited[i]) {
                continue;
            }

            visited[i] = true;

            dfs(arr, visited, curr + arr[i]);

            visited[i] = false;
        }


    }
    
    private boolean isPrime(int num) {
        
        if (num < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            
            if (num % i ==0) {
                return false;
            }
            
        }
        
        return true;
    }


}