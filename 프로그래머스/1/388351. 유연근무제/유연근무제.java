class Solution {
    public static int solution(int[] schedules, int[][] timelogs, int startday) {
        int answer = 0;

        startday -= 1;



            for (int i = 0; i < timelogs.length; i++) {

                boolean isGifted = true;

                int schedule = schedules[i];

                for (int j = 0; j < timelogs[i].length; j++) {

                    if (startday >= 5) {
                        startday = (startday + 1) % 7;
                        continue;
                    }

                    int work = timelogs[i][j];

                    int limit = convert(schedule + 10);

                    if (work > limit) {
                        isGifted = false;
                    }

                    startday = (startday + 1) % 7;


                }

                if (isGifted) {
                    answer++;
                }
            }




        return answer;
    }

    public static void main(String[] args) {
        int[] schedules = {700, 800, 1100};
        int[][] timelogs = {{710, 2359, 1050, 700, 650, 631, 659}, {800, 801, 805, 800, 759, 810, 809}, {1105, 1001, 1002, 600, 1059, 1001, 1100}};

        int startDay = 5;

        System.out.println(solution(schedules, timelogs, startDay));
    }

    private static int convert(int time) {
        int hour = time / 100;

        int minute = time % 100;

        if (minute / 60 != 0) {
            hour = hour + minute / 60;
            minute = minute % 60;
        }

        return (hour * 100) + minute;
    }


}