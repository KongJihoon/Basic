import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

class Solution {
    public int[] solution(int[] answers) {

        int[][] soopojas = {{1, 2, 3, 4, 5}, {2, 1, 2, 3, 2, 4, 2, 5}, {3, 3, 1, 1, 2, 2, 4, 4, 5, 5}};

        List<Integer> list = new ArrayList<>();
        
        int[] scores = new int[soopojas.length];

        for (int i = 0; i < answers.length; i++) {
            
            int answer = answers[i];

            for (int j = 0; j < soopojas.length; j++) {
                
                int soopoja = soopojas[j][i % soopojas[j].length];
                
                if (answer == soopoja) {
                    scores[j]++;
                }
            }
        }

        int maxValue = Arrays.stream(scores).max().getAsInt();

        for (int i = 0; i < scores.length; i++) {
            
            if (scores[i] == maxValue) {
                list.add(i + 1);
            }
        }


        return list.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
}