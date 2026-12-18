import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();

        while (n-- > 0) {

            String str = br.readLine();

            Stack<Character> stack = new Stack<>();

            for (int i = 0; i < str.length(); i++) {

                char c = str.charAt(i);

                if (!stack.isEmpty() && stack.peek() == '(' && c == ')') {
                    stack.pop();
                    continue;
                }

                stack.push(c);

            }



            if (stack.isEmpty()) {
                sb.append("YES").append("\n");
            } else {
                sb.append("NO").append("\n");
            }
        }


        System.out.println(sb);


    }

}
