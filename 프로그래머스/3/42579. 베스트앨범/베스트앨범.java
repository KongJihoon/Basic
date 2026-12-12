import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        int[] answer = {};

        Map<String, Integer> totalPlay = new HashMap<>();
        Map<String, List<Song>> songsByGenre = new HashMap<>();

        for (int i = 0; i < genres.length; i++) {
            
            String genre = genres[i];
            int play = plays[i];
            
            totalPlay.put(genre, totalPlay.getOrDefault(genre, 0) + play);
            
            if (!songsByGenre.containsKey(genre)) {
                songsByGenre.put(genre, new ArrayList<>());
            }
            
            songsByGenre.get(genre).add(new Song(play, i));
        }
        
        List<String> sortedByGenre = new ArrayList<>(songsByGenre.keySet());
        
        sortedByGenre.sort((g1, g2) -> totalPlay.get(g2) - totalPlay.get(g1));
        
        List<Integer> list = new ArrayList<>();
        
        for (String genre : sortedByGenre) {
            
            List<Song> songs = songsByGenre.get(genre);
            
            songs.sort((s1, s2) -> {
                if (s1.play == s2.play) {
                    return s1.index - s2.index;
                }
                
                return s2.play - s1.play;
            });
            
            list.add(songs.get(0).index);
            
            if (songs.size() >= 2) {
                list.add(songs.get(1).index);
            }
            
        }
        
        return list.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
    
    public class Song {
        
        private int play;
        private int index;
        
        public Song(int play, int index) {
            this.play = play;
            this.index = index;
        }
        
    }
}