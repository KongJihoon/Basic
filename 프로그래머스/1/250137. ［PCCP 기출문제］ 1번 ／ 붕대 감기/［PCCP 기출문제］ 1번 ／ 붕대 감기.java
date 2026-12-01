class Solution {
    public static int solution(int[] bandage, int health, int[][] attacks) {


        int start = 0;
        int end = attacks[attacks.length - 1][0];

        int healCountMax = bandage[0];
        int heal = bandage[1];
        int bonusHeal = bandage[2];
        int healCount = 0;


        int curHealth = health;

        int idx = 0;

        while (start <= end) {

            if (attacks[idx][0] == start) {
                curHealth = Math.max(0, curHealth - attacks[idx][1]);
                idx++;
                healCount = 1;
                start++;

                if (curHealth == 0) {
                    return -1;
                }
                continue;
            }


            if (healCount != 0) {

                if (curHealth == health) {
                    healCount++;
                    start++;
                    continue;
                }

                if (healCount == healCountMax) {
                    curHealth = Math.min(health, curHealth + heal + bonusHeal);
                    healCount = 1;
                    start++;
                    continue;
                }
                curHealth = Math.min(health, curHealth + heal);
            }


            healCount++;
            start++;

        }



        return curHealth;
    }

    public static void main(String[] args) {
        int[] bondage = {5,1,5};
        int health = 30;

        int[][] attacks = {{2,10}, {9,15}, {10, 5}, {11, 5}};

        System.out.println(solution(bondage,health, attacks));
    }
}