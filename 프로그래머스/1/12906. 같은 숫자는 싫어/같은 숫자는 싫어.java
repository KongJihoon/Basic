import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Solution {
    public int[] solution(int []arr) {
        int[] answer = {};

        Stack<Integer> stack = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            
            if (!stack.isEmpty() && arr[i] == stack.peek()) {
                continue;
            }
            
            stack.push(arr[i]);
            
        }
        
        answer = new int[stack.size()];

        for (int i = 0; i < answer.length; i++) {
            
            answer[i] = stack.pop();
            
        }

        return answer;
    }
}