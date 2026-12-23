import java.util.HashSet;
import java.util.Set;

class Solution {

    private static final Set<Integer> set = new HashSet<>();

    public static int solution(String numbers) {
        int answer = 0;

        boolean[] visited = new boolean[numbers.length()];

        String cur = "";

        dfs(cur, numbers, visited);

        for (int num : set) {

            if (isPrime(num)) {
                answer++;
            }

        }


        return answer;
    }

    private static void dfs(String cur, String numbers, boolean[] visited) {

        for (int i = 0; i < numbers.length(); i++) {

            if (!visited[i]) {

                String number = String.valueOf(numbers.charAt(i));

                String next = cur + number;

                set.add(Integer.parseInt(next));

                visited[i] = true;

                dfs(next, numbers, visited);

                visited[i] = false;

            }

        }


    }


    private static boolean isPrime(int number) {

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

    public static void main(String[] args) {

        String numbers = "17";

        System.out.println(solution(numbers));

    }
}