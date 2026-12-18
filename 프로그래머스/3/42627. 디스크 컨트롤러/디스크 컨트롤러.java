import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int solution(int[][] jobs) {
        int answer = 0;

        List<Disk> disks = new ArrayList<>();

        for (int i = 0; i < jobs.length; i++) {

            int reqTime = jobs[i][0];
            int useTime = jobs[i][1];

            disks.add(new Disk(useTime, reqTime, i));
        }


        disks.sort((d1, d2) -> {

            if (d1.reqTime != d2.reqTime) {
                return d1.reqTime - d2.reqTime;
            }

            return d1.index - d2.index;
        });

        int idx = 0;
        int time = 0;

        PriorityQueue<Disk> pq = new PriorityQueue<>();

        while (idx < jobs.length || !pq.isEmpty()) {

            while (idx < jobs.length && disks.get(idx).reqTime <= time) {

                Disk disk = disks.get(idx);

                pq.offer(disk);

                idx++;
            }

            if (!pq.isEmpty()) {

                Disk disk = pq.poll();

                time += disk.useTime;

                answer += time - disk.reqTime;

            } else {
                time = disks.get(idx).reqTime;
            }


        }



        return answer / jobs.length;
    }


    public class Disk implements Comparable<Disk> {

        private final int useTime;
        private final int reqTime;
        private final int index;

        public Disk(int useTime, int reqTime, int index) {
            this.useTime = useTime;
            this.reqTime = reqTime;
            this.index = index;
        }

        @Override
        public int compareTo(Disk o) {

            if (this.useTime != o.useTime) {
                return this.useTime - o.useTime;
            }

            if (this.reqTime != o.reqTime) {
                return this.reqTime - o.reqTime;
            }

            return this.index - o.index;
        }
    }

}