import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());


        while (n-- > 0) {

            Stack<Character> stack = new Stack<>();

            String value = br.readLine();

            boolean valid = true;

            for (int i = 0; i < value.length(); i++) {

                char c = value.charAt(i);

                if (c == '(') {
                    stack.push(c);
                } else {
                    if (stack.isEmpty()) {
                        valid = false;
                        break;
                    }
                    
                    stack.pop();
                }
            }


            System.out.println(stack.isEmpty() && valid ? "YES" : "NO");
        }

    }

}
