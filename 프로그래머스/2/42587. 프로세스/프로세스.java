import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {


        Queue<Priority> queue = new ArrayDeque<>();

        for (int i = 0; i < priorities.length; i++) {
            
            queue.offer(new Priority(i, priorities[i]));
            
        }

        List<Integer> sortedPriorities = new ArrayList<>();
        
        for (int priority : priorities) {
            sortedPriorities.add(priority);
        }
        
        sortedPriorities.sort((p1, p2) -> p2 - p1);
        
        int idx = 0;
        int cnt = 0;
        
        while (!queue.isEmpty()) {
            
            Priority priority = queue.poll();
            
            
            if (sortedPriorities.get(idx) == priority.getPriority()) {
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