import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[] solution(String[] genres, int[] plays) {

        Map<String, Integer> totalPlay = new HashMap<>();

        Map<String, List<Song>> songByGenre = new HashMap<>();
        
        for (int i = 0; i < genres.length; i++) {

            String genre = genres[i];
            int play = plays[i];

            totalPlay.put(genre, totalPlay.getOrDefault(genre, 0) + play);
            
            if (!songByGenre.containsKey(genre)) {
                songByGenre.put(genre, new ArrayList<>());
            }
            
            songByGenre.get(genre).add(new Song(play, i));

        }
        
        List<String> sortedGenre = new ArrayList<>(songByGenre.keySet());
        
        sortedGenre.sort((g1, g2) -> totalPlay.get(g2) - totalPlay.get(g1));
        
        List<Integer> answer = new ArrayList<>();
        
        for (String genre : sortedGenre) {
            
            List<Song> list = songByGenre.get(genre);
            
            list.sort((s1, s2) -> {
                if (s1.play == s2.play) {
                    return s1.idx - s2.idx;
                }
                return s2.play - s1.play;
            });
            
            answer.add(list.get(0).idx);
            
            if (list.size() >= 2) {
                answer.add(list.get(1).idx);
            }
            
        }


        return answer.stream()
                .mapToInt(Integer::intValue)
                .toArray();

    }

    private class Song {
        int play;
        int idx;

        public Song(int play, int idx) {
            this.play = play;
            this.idx = idx;
        }
    }

}