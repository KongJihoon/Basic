import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[] solution(int[] answers) {
        int[] answer = {};

        int[] scores = new int[3];

        int[][] soopojas = {{1, 2, 3, 4, 5}, {2, 1, 2, 3, 2, 4, 2, 5}, {3, 3, 1, 1, 2, 2, 4, 4, 5, 5}};

        for (int i = 0; i < answers.length; i++) {


            for (int j = 0; j < soopojas.length; j++) {

                int soopoja = soopojas[j][i % soopojas[j].length];

                if (answers[i] == soopoja) {
                    scores[j]++;
                }

            }
        }

        int maxValue = Arrays.stream(scores).max().getAsInt();

        List<Integer> list = new ArrayList<>();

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