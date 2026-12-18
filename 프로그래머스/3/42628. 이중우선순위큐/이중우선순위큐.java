import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int[] solution(String[] operations) {
        int[] answer = {};

        PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());
        PriorityQueue<Integer> min = new PriorityQueue<>();
        
        
        for (String operation : operations) {

            String[] parts = operation.split(" ");
            
            String command = parts[0];
            int value = Integer.parseInt(parts[1]);
            
            if (command.equals("I")) {
                max.offer(value);
                min.offer(value);
            } else {
                
                if (max.isEmpty()) {
                    continue;
                }
                
                if (value < 0) {
                    max.remove(min.poll());
                } else {
                    min.remove(max.poll());
                }
                
            }
        }
        
        if (max.isEmpty()) {
            return new int[]{0, 0};
        }
        
        return new int[]{max.peek(), min.peek()};
    }
}