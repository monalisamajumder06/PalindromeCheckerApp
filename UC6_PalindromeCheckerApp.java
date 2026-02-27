import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class UC6_PalindromeCheckerApp {

    public static void main(String[] args) {
        String input = "civic";

        System.out.println("Input Text: " + input);
        System.out.println("Is it Palindrome? : " + palindromeCheckerStackQueue(input));
    }

    static boolean palindromeCheckerStackQueue(String s) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        // Insert characters into stack and queue
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            stack.push(ch);
            queue.offer(ch);
        }

        // Compare stack (LIFO) and queue (FIFO)
        while (!stack.isEmpty()) {
            if (stack.pop() != queue.poll()) {
                return false;
            }
        }
        return true;
    }
}