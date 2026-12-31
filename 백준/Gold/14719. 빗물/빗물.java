import java.io.*;
import java.util.*;

public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] blocks = new int[m];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < blocks.length; i++) {
            blocks[i] = Integer.parseInt(st.nextToken());
        }

        int count = 0;

        for (int i = 0; i < blocks.length; i++) {

            int leftMax = 0;
            int rightMax = 0;

            for (int j = 0; j < i; j++) {

                leftMax = Math.max(leftMax, blocks[j]);
            }

            for (int j = i + 1; j < m; j++) {

                rightMax = Math.max(rightMax, blocks[j]);
            }

            int water = Math.min(leftMax, rightMax) - blocks[i];

            if (water > 0) {
                count += water;
            }


        }

        System.out.println(count);

    }




}
