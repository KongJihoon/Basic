import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());


        while (n-- > 0) {

            Stack<Character> stack = new Stack<>();

            String str = br.readLine();

            for (int i = 0; i < str.length(); i++) {

                char c = str.charAt(i);

                if (!stack.isEmpty() && stack.peek() == '(' && c == ')') {
                    stack.pop();
                    continue;
                }

                stack.push(c);
            }

            if (!stack.isEmpty()) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }

        }
    }

}
