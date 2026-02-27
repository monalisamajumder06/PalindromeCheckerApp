import java.util.Stack;

public class UC5_PalindromeCheckerApp {

    public static void main(String[] args) {
        String input = "noon";

        System.out.println("Input Text: " + input);
        System.out.println("Is it Palindrome? : " + palindromeCheckerStack(input));
    }

    static boolean palindromeCheckerStack(String s) {
        Stack<Character> stack = new Stack<>();

        // Push all characters onto stack
        for (int i = 0; i < s.length(); i++) {
            stack.push(s.charAt(i));
        }

        // Pop and compare
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != stack.pop()) {
                return false;
            }
        }
        return true;
    }
}