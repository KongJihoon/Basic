import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int[] solution(String[] operations) {

        PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());
        PriorityQueue<Integer> min = new PriorityQueue<>();

        for (String operation : operations) {

            String[] part = operation.split(" ");

            String command = part[0];
            int value = Integer.parseInt(part[1]);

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

        if (max.isEmpty() || min.isEmpty()) {
            return new int[]{0,0};
        }


        return new int[]{max.peek(), min.peek()};
    }
}