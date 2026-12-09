import java.util.HashMap;
import java.util.Map;

class Solution {
    public static String solution(String[] participant, String[] completion) {
        String answer = "";

        Map<String, Integer> map = new HashMap<>();

        for (String name : participant) {

            map.put(name, map.getOrDefault(name, 0) + 1);
        }

        for (String name : completion) {

            map.put(name, map.get(name) - 1);

        }

        for (String name : map.keySet()) {

            if (map.get(name) != 0) {
                answer = name;
                break;
            }

        }


        return answer;
    }

    public static void main(String[] args) {
        String[] participant = {"leo", "kiki", "eden"};
        String[] completion = {"eden", "kiki"};

        System.out.println(solution(participant, completion));
    }
}