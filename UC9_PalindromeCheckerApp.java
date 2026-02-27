public class UC9_PalindromeCheckerApp {

    public static void main(String[] args) {

        // Define the input string
        String input = "level";

        // Check palindrome using recursion
        boolean isPalindrome = isPalindromeRecursive(input, 0, input.length() - 1);

        // Output
        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }

    // Recursive method to check palindrome
    static boolean isPalindromeRecursive(String s, int start, int end) {

        // Base case: when pointers cross or meet
        if (start >= end) {
            return true;
        }

        // If characters do not match
        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }

        // Recursive call
        return isPalindromeRecursive(s, start + 1, end - 1);
    }
}