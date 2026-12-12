import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        List<Coordinate> list = new ArrayList<>();

        while (n-- > 0) {

            StringTokenizer st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            list.add(new Coordinate(x, y));

        }

        list.sort((c1, c2) -> {
            if (c1.x == c2.x) {
                return c1.y - c2.y;
            }

            return c1.x - c2.x;
        });

        StringBuilder sb = new StringBuilder();

        for (Coordinate coordinate : list) {

            sb.append(coordinate.x).append(" ").append(coordinate.y).append("\n");


        }

        System.out.println(sb);

    }

    public static class Coordinate {
        private int x;
        private int y;

        public Coordinate(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}