import java.util.HashMap;
import java.util.Map;

class Solution {
    public int solution(String[] friends, String[] gifts) {
        int answer = 0;
        
        // 주고받은 기록이 있고, 이번 달까지 두사람 더 많은 선물을 준사람이 선물 하나
        // 없거나, 같으면 선물 지수가 큰쪽이 하나 받는다.
        
        int len = friends.length;
        
        int[][] giftCount = new int[len][len];
        int[] giftScore = new int[len];
        int[] nextGift = new int[len];

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < friends.length; i++) {
            map.put(friends[i], i);
        }


        for (int i = 0; i < gifts.length; i++) {
            
            String[] parts = gifts[i].split(" ");
            
            String giver = parts[0];
            String receiver = parts[1];
            
            int giverIdx = map.get(giver);
            int receiverIdx = map.get(receiver);
            
            giftCount[giverIdx][receiverIdx]++;
            
            giftScore[giverIdx]++;
            giftScore[receiverIdx]--;
        }

        for (int i = 0; i < giftCount.length; i++) {

            for (int j = i + 1; j < giftCount.length; j++) {
                
                if (giftCount[i][j] > giftCount[j][i]) {
                    nextGift[i]++;
                } else if (giftCount[i][j] < giftCount[j][i]) {
                    nextGift[j]++;
                } else {
                    
                    if (giftScore[i] > giftScore[j]) {
                        nextGift[i]++;
                    } else if (giftScore[i] < giftScore[j]) {
                        nextGift[j]++;
                    }

                }

            }
        }

        for (int i = 0; i < nextGift.length; i++) {
            
            answer = Math.max(answer, nextGift[i]);
            
        }
        
        
        return answer;
    }
}