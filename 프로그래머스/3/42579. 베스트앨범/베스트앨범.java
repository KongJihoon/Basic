import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[] solution(String[] genres, int[] plays) {

        Map<String, Integer> totalPlay = new HashMap<>();

        Map<String, List<Songs>> songsByGenre = new HashMap<>();

        for (int i = 0; i < genres.length; i++) {

            String genre = genres[i];
            int play = plays[i];

            totalPlay.put(genre, totalPlay.getOrDefault(genre, 0) + play);

            if (!songsByGenre.containsKey(genre)) {
                songsByGenre.put(genre, new ArrayList<>());
            }

            songsByGenre.get(genre).add(new Songs(play, i));

        }

        List<String> sortByTotal = new ArrayList<>(totalPlay.keySet());

        sortByTotal.sort((a, b) -> totalPlay.get(b) - totalPlay.get(a));

        List<Integer> result = new ArrayList<>();

        for (String genre : sortByTotal) {

            List<Songs> songs = songsByGenre.get(genre);

            songs.sort((p1, p2) -> {

                if (p1.play == p2.play) {
                    return p1.idx - p2.idx;
                }

                return p2.play - p1.play;
            });

            result.add(songs.get(0).idx);

            if (songs.size() >= 2) {
                result.add(songs.get(1).idx);
            }

        }

        return result.stream()
                .mapToInt(Integer::intValue)
                .toArray();

    }




    class Songs {

        private int play;
        private int idx;

        public Songs(int play, int idx) {
            this.play = play;
            this.idx = idx;
        }
    }
}