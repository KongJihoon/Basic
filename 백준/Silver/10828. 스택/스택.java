import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;

        MyStack myStack = new MyStack();

        while (n-- > 0) {

            st = new StringTokenizer(br.readLine());

            String command = st.nextToken();

            if (command.equals("push")) {
                int num = Integer.parseInt(st.nextToken());
                myStack.push(num);
            } else if (command.equals("pop")) {
                System.out.println(myStack.pop());
            } else if (command.equals("size")) {

                System.out.println(myStack.getSize());
            } else if (command.equals("empty")) {
                System.out.println(myStack.isEmpty());
            } else if (command.equals("top")) {

                System.out.println(myStack.getTop());
            }
        }

    }


    public static class MyStack {

        private final List<Integer> list;

        public MyStack() {
            list = new ArrayList<>();
        }


        public void push(int n) {

            list.add(n);
        }

        public int getTop() {
            if (list.isEmpty()) {
                return -1;
            }

            return list.get(list.size() - 1);
        }

        public int pop() {
            if (list.isEmpty()) {
                return -1;
            }

            return list.remove(list.size() - 1);
        }

        public int getSize() {

            return list.size();
        }

        public int isEmpty() {
            if (list.isEmpty()) {
                return 1;
            }

            return 0;
        }


    }
}