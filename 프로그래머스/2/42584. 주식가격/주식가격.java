import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

class Solution {
    public static int[] solution(int[] prices) {


        int[] answer = new int[prices.length];

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < prices.length; i++) {


            while (!stack.isEmpty() && prices[stack.peek()] > prices[i]) {

                int idx = stack.pop();
                answer[idx] = i - idx;

            }

            stack.push(i);

        }

        while (!stack.isEmpty()) {

            int idx = stack.pop();

            answer[idx] = prices.length - 1 - idx;

        }


        return answer;
    }


    public static void main(String[] args) {
        int[] prices = {1,2,3,2,3};

        System.out.println(Arrays.toString(solution(prices)));
    }

}