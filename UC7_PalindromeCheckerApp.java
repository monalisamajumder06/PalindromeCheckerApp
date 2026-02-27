import java.util.Deque;
import java.util.ArrayDeque;

public class UC7_PalindromeCheckerApp {

    public static void main(String[] args) {
        String input = "refer";

        System.out.println("Input Text: " + input);
        System.out.println("Is it Palindrome? : " + palindromeCheckerDeque(input));
    }

    static boolean palindromeCheckerDeque(String s) {
        Deque<Character> deque = new ArrayDeque<>();

        // Add characters to deque
        for (int i = 0; i < s.length(); i++) {
            deque.addLast(s.charAt(i));
        }

        // Compare from both ends
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }
}