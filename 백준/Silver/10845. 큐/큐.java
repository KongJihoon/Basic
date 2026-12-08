import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;

        MyQueue myQueue = new MyQueue();

        while (n-- > 0) {

            st = new StringTokenizer(br.readLine());

            String command = st.nextToken();

            switch (command) {
                case "push":
                    myQueue.push(Integer.parseInt(st.nextToken()));
                    break;
                case "pop":
                    System.out.println(myQueue.pop());
                    break;
                case "size":
                    System.out.println(myQueue.getSize());
                    break;
                case "empty":
                    System.out.println(myQueue.isEmpty());
                    break;
                case "front":
                    System.out.println(myQueue.front());
                    break;
                case "back":
                    System.out.println(myQueue.back());
                    break;
            }

        }


    }


    public static class MyQueue {

        private final List<Integer> list;

        public MyQueue() {
            list = new ArrayList<>();
        }


        public void push(int n) {

            list.add(n);
        }

        public int pop() {
            if (list.isEmpty()) {
                return -1;
            }

            return list.remove(0);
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
        
        public int front() {
            if (list.isEmpty()) {
                return -1;
            }
            
            return list.get(0);
        }
        
        public int back() {
            if (list.isEmpty()) {
                return -1;
            }
            
            return list.get(list.size() - 1);
        }


    }
}