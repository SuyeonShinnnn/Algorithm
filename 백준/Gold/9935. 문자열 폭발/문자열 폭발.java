import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str1 = br.readLine();
        String str2 = br.readLine();

        Stack<Character> stack = new Stack<>();

        int idx = 0;
        for (int i = 0; i < str1.length(); i++) {
            char curr = str1.charAt(i);
            stack.push(curr);

            if (stack.peek() == str2.charAt(str2.length() - 1)) {
                Stack<Character> tmp = new Stack<>();

                for (int j = str2.length() - 1; j >= 0; j--) {
                    if (stack.isEmpty() || (stack.peek() != str2.charAt(j))) {
                        stack.push(tmp.pop());
                        while (!tmp.isEmpty()) {
                            stack.push(tmp.pop());
                        }
                        break;
                    }
                    if (stack.peek() == str2.charAt(j)) {
                        tmp.push(stack.pop());
                    }
                }
            }
        }

        StringBuilder answer = new StringBuilder();
        while (!stack.isEmpty()) {
            answer.append(stack.pop());
        }
        answer.reverse();

        if (answer.length() == 0) {
            System.out.println("FRULA");
        } else {
            System.out.println(answer);
        }
    }
}