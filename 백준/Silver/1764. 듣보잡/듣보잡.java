import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int cnt = n + m;

        Map<String, Integer> map = new HashMap<>();
        while (cnt-- > 0) {

            String name = br.readLine();

            map.put(name, map.getOrDefault(name, 0) + 1);

        }

        List<String> list = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            if (entry.getValue() > 1) {
                list.add(entry.getKey());
            }
        }

        list.sort(Comparator.naturalOrder());

        StringBuilder sb = new StringBuilder();
        sb.append(list.size()).append("\n");

        for (String name : list) {
            sb.append(name).append("\n");
        }

        System.out.println(sb);
    }


}