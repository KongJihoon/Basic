import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {

        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < bridge_length; i++) {
            queue.add(0);
        }

        int time = 0;
        int idx = 0;
        int currWeight = 0;

        while (idx < truck_weights.length) {

            currWeight -= queue.poll();
            

            time++;

            if (currWeight + truck_weights[idx] <= weight) {

                currWeight += truck_weights[idx];
                queue.offer(truck_weights[idx]);

                idx++;
            } else {

                queue.offer(0);
            }



        }


        return time + bridge_length;
    }
}