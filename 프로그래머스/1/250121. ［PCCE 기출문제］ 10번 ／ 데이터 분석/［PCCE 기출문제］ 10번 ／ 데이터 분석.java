import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {


        Map<String, Integer> map = Map.of(
                "code", 0,
                "date", 1,
                "maximum", 2,
                "remain", 3
        );

        int extIndex = map.get(ext);
        int sortByIndex = map.get(sort_by);

        return Arrays.stream(data)
                .filter(item -> item[extIndex] < val_ext)
                .sorted(Comparator.comparingInt(item -> item[sortByIndex]))
                .toArray(int[][]::new);
    }
}