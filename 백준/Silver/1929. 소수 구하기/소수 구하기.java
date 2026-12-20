import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        boolean[] isPrime = new boolean[m + 1];

        isPrime[0] = true;
        isPrime[1] = true;

        for (int i = 2; i * i <= m; i++) {

            if (!isPrime[i]) {

                for (int j = i * i; j <= m; j+=i) {
                    isPrime[j] = true;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = n; i <= m; i++) {

            if (!isPrime[i]) {
                sb.append(i).append("\n");
            }

        }

        System.out.println(sb);


    }



}
