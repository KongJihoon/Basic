import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int solution(int[][] jobs) {
        int answer = 0;

        PriorityQueue<Disk> pq = new PriorityQueue<>();

        Disk[] disks = new Disk[jobs.length];

        for (int i = 0; i < jobs.length; i++) {

            int requestTime = jobs[i][0];
            int useTime = jobs[i][1];

            disks[i] = new Disk(useTime, requestTime, i);
        }

        Arrays.sort(disks, (d1, d2) -> {

            if (d1.requestTime != d2. requestTime) {
                return d1.requestTime - d2.requestTime;
            }

            return d1.idx - d2.idx;
        });


        int time = 0;
        int sum = 0;
        int idx = 0;

        while (idx < jobs.length || !pq.isEmpty()) {

            while (idx < jobs.length && disks[idx].requestTime <= time) {
                pq.offer(disks[idx]);
                idx++;
            }

            if (!pq.isEmpty()) {
                Disk cur = pq.poll();

                time += cur.useTime;
                sum += time - cur.requestTime;

            } else {
                time = disks[idx].requestTime;
            }


        }


        return sum / jobs.length;
    }


    public class Disk implements Comparable<Disk>{

        private final int useTime;
        private final int requestTime;
        private final int idx;

        public Disk(int useTime, int requestTime, int idx) {
            this.useTime = useTime;
            this.requestTime = requestTime;
            this.idx = idx;
        }

        @Override
        public int compareTo(Disk d) {

            if (this.useTime != d.useTime) {
                return this.useTime - d.useTime;
            }

            if (this.requestTime != d.requestTime) {
                return this.requestTime - d.requestTime;
            }


            return this.idx - d.idx;
        }
    }

}