import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    public int solution(int[] priorities, int location) {

        Queue<Priority> queue = new ArrayDeque<>();

        for (int i = 0; i < priorities.length; i++) {

            queue.offer(new Priority(i, priorities[i]));

        }

        List<Integer> sortedPriority = new ArrayList<>();

        for (int priority: priorities) {
            sortedPriority.add(priority);
        }

        sortedPriority.sort((n1, n2) -> n2 - n1);

        int count = 0;
        int idx = 0;
        while (!queue.isEmpty()) {

            Priority priority = queue.poll();

            if (priority.priority == sortedPriority.get(idx)) {
                count++;

                if (priority.index == location) {
                    return count;
                }

                idx++;
            } else {
                queue.offer(priority);
            }


        }


        return count;
    }


    public class Priority {
        private final int index;
        private final int priority;


        public Priority(int index, int priority) {
            this.index = index;
            this.priority = priority;
        }
    }
}