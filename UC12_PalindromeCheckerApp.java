import java.util.Stack;
import java.util.Deque;
import java.util.ArrayDeque;

/* ===============================
   Strategy Interface
   =============================== */
interface PalindromeStrategy {
    boolean isPalindrome(String input);
}

/* ===============================
   Stack-based Strategy
   =============================== */
class StackStrategy implements PalindromeStrategy {

    @Override
    public boolean isPalindrome(String input) {
        Stack<Character> stack = new Stack<>();

        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        for (char c : input.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }
}

/* ===============================
   Deque-based Strategy
   =============================== */
class DequeStrategy implements PalindromeStrategy {

    @Override
    public boolean isPalindrome(String input) {
        Deque<Character> deque = new ArrayDeque<>();

        for (char c : input.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }
}

/* ===============================
   Context Class
   =============================== */
class PalindromeContext {

    private PalindromeStrategy strategy;

    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean checkPalindrome(String input) {
        return strategy.isPalindrome(input);
    }
}

/* ===============================
   Main Application
   =============================== */
public class UC12_PalindromeCheckerApp {

    public static void main(String[] args) {

        String input = "level";

        PalindromeContext context = new PalindromeContext();

        // Choose Stack Strategy at runtime
        context.setStrategy(new StackStrategy());
        System.out.println("Using Stack Strategy:");
        System.out.println("Is Palindrome? : " + context.checkPalindrome(input));

        // Switch to Deque Strategy at runtime
        context.setStrategy(new DequeStrategy());
        System.out.println("\nUsing Deque Strategy:");
        System.out.println("Is Palindrome? : " + context.checkPalindrome(input));
    }
}
