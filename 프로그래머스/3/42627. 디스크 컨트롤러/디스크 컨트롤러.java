import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

class Solution {


    public static void main(String[] args) {
        int[][] jobs = {{0,3}, {1,9}, {3, 5}};

        System.out.println(solution(jobs));
    }

    public static int solution(int[][] jobs) {
        int answer = 0;

        PriorityQueue<Disk> pq = new PriorityQueue<>((p1, p2) -> {

            if (p1.useTime != p2.useTime) {
                return p1.useTime - p2.useTime;
            }

            if (p1.reqTime != p2.reqTime) {
                return p1.reqTime - p2.reqTime;
            }

            return p1.index - p2.index;
        });

        List<Disk> disks = new ArrayList<>();

        for (int i = 0; i < jobs.length; i++) {

            int reqTime = jobs[i][0];
            int useTime = jobs[i][1];

            disks.add(new Disk(i, reqTime, useTime));

        }

        disks.sort((d1, d2) -> {
            if (d1.reqTime != d2.reqTime) {
                return d1.reqTime - d2.reqTime;
            }

            return d1.index - d2.index;
        });

        int time = 0;
        int idx = 0;
        int sum = 0;

        while (idx < disks.size() || !pq.isEmpty()) {


            while (idx < disks.size() && disks.get(idx).reqTime <= time) {
                pq.offer(disks.get(idx));
                idx++;
            }

            if (!pq.isEmpty()) {

                Disk disk = pq.poll();

                time += disk.useTime;

                sum += time - disk.reqTime;

            } else {
                time = disks.get(idx).reqTime;
            }

        }


        return sum / disks.size();
    }


    public static class Disk {

        private final int index;
        private final int reqTime;
        private final int useTime;

        public Disk(int index, int reqTime, int useTime) {
            this.index = index;
            this.reqTime = reqTime;
            this.useTime = useTime;
        }
    }

}