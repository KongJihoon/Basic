import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());


        StringBuilder sb = new StringBuilder();

        PriorityQueue<Integer> pq = new PriorityQueue<>((n1, n2) -> {

            if (Math.abs(n1) == Math.abs(n2)) {
                return Integer.compare(n1, n2);
            }

            return Integer.compare(Math.abs(n1), Math.abs(n2));
        });

        while (n-- > 0) {

            int num = Integer.parseInt(br.readLine());

            if (num == 0) {
                if (pq.isEmpty()) {
                    sb.append(0).append("\n");
                    continue;
                }

                sb.append(pq.poll()).append("\n");
            } else {
                pq.offer(num);
            }
        }
        System.out.println(sb);


    }

}
