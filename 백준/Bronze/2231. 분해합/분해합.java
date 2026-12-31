import java.io.*;
import java.util.*;
import java.util.stream.IntStream;

public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        int n = Integer.parseInt(br.readLine());

        int max = 0;

        for (int i = 1; i < n; i++) {

            int sum = i;
            int num = i;


            while (num > 0) {

                sum += num % 10;

                num /= 10;

            }

            if (sum == n) {
                max = i;
                break;
            }


        }

        System.out.println(max);
    }



}
