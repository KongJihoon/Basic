import java.io.*;
import java.util.*;
import java.util.stream.IntStream;

public class Main {

    private static StringBuilder sb = new StringBuilder();

    private static int max = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int answer = 0;

        for (int i = 1; i < n; i++) {

            int sum = i;

            int number = i;

            while (number > 0) {

                sum += number % 10;
                
                number /= 10;

            }

            if (sum == n) {
                answer = i;
                break;
            }

        }

        System.out.println(answer);


    }




}
