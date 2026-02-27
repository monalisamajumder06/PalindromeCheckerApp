import java.util.Stack;
import java.util.Deque;
import java.util.ArrayDeque;

public class UC13_PalindromeCheckerApp {

    public static void main(String[] args) {

        String input = "neveroddoreven"; // moderately long palindrome

        // Two Pointer Method
        long start = System.nanoTime();
        boolean result1 = twoPointerPalindrome(input);
        long end = System.nanoTime();
        long timeTwoPointer = end - start;

        // Stack Method
        start = System.nanoTime();
        boolean result2 = stackPalindrome(input);
        end = System.nanoTime();
        long timeStack = end - start;

        // Deque Method
        start = System.nanoTime();
        boolean result3 = dequePalindrome(input);
        end = System.nanoTime();
        long timeDeque = end - start;

        // Display Results
        System.out.println("Input : " + input);
        System.out.println("\n--- Palindrome Performance Comparison ---");
        System.out.println("Two Pointer Method : " + result1 + " | Time = " + timeTwoPointer + " ns");
        System.out.println("Stack Method       : " + result2 + " | Time = " + timeStack + " ns");
        System.out.println("Deque Method       : " + result3 + " | Time = " + timeDeque + " ns");
    }

    // Two Pointer Approach
    static boolean twoPointerPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    // Stack Approach
    static boolean stackPalindrome(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            stack.push(c);
        }
        for (char c : s.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    // Deque Approach
    static boolean dequePalindrome(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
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