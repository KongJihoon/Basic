import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;

        Queue<Priority> queue = new ArrayDeque<>();

        List<Integer> sortedPriority = new ArrayList<>();

        for (int i = 0; i < priorities.length; i++) {

            queue.offer(new Priority(i, priorities[i]));

            sortedPriority.add(priorities[i]);

        }

        sortedPriority.sort(Comparator.reverseOrder());

        int idx = 0;
        int cnt = 0;

        while (idx < priorities.length) {

            Priority priority = queue.poll();

            if (sortedPriority.get(idx) == priority.getPriority()) {
                
                cnt++;
                
                if (priority.getIndex() == location) {
                    return cnt;
                }
                idx++;
                
            } else {
                queue.offer(priority);
            }



        }


        return cnt;
    }


    public class Priority {

        private final int index;
        private final int priority;

        public Priority(int index, int priority) {
            this.index = index;
            this.priority = priority;
        }

        public int getIndex() {
            return index;
        }

        public int getPriority() {
            return priority;
        }
    }
}