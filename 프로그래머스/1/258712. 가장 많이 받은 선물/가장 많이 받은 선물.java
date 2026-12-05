import java.util.HashMap;
import java.util.Map;

class Solution {
    public int solution(String[] friends, String[] gifts) {
        int answer = 0;

        int len = friends.length;

        int[][] giftCount = new int[len][len];

        int[] giftScore = new int[len];

        int[] nextGiftSCount = new int[len];

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < friends.length; i++) {

            map.put(friends[i], i);
        }

        for (String gift : gifts) {

            String[] parts = gift.split(" ");

            int giver = map.get(parts[0]);
            int receiver = map.get(parts[1]);

            giftCount[giver][receiver]++;

            giftScore[giver]++;
            giftScore[receiver]--;
        }

        for (int i = 0; i < giftCount.length; i++) {
            for (int j = i + 1; j < giftCount[i].length; j++) {


                if (giftCount[i][j] > giftCount[j][i]) {
                    nextGiftSCount[i]++;
                } else if (giftCount[i][j] < giftCount[j][i]) {
                    nextGiftSCount[j]++;
                } else {
                    if (giftScore[i] > giftScore[j]) {
                        nextGiftSCount[i]++;
                    } else if (giftScore[i] < giftScore[j]){
                        nextGiftSCount[j]++;
                    }
                }


            }
        }

        for (int score : nextGiftSCount) {
            answer = Math.max(answer, score);
        }


        return answer;
    }
}