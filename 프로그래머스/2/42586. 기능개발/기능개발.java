import java.util.*;

class Solution {
    public static int[] solution(int[] progresses, int[] speeds) {

        List<Integer> list = new ArrayList<>();

        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < progresses.length; i++) {

            int remainProgress = 100 - progresses[i];
            int speed = speeds[i];

            int period = 0;

            if (remainProgress % speed != 0) {
                period = remainProgress / speed + 1;
            } else {
                period = remainProgress / speed;
            }

            if (!queue.isEmpty() && queue.peek() < period) {

                list.add(queue.size());
                while (!queue.isEmpty()) {
                    queue.poll();
                }
            }

            queue.add(period);



        }

        if (!queue.isEmpty()) {
            list.add(queue.size());
        }


        return list.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }

    public static void main(String[] args) {
        int[] progresses = {95, 90, 99, 99, 80, 99};
        int[] speeds =  {1,1,1,1,1,1};

        System.out.println(Arrays.toString(solution(progresses, speeds)));
    }
}