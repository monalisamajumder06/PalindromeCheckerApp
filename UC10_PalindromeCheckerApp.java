public class UC10_PalindromeCheckerApp {

    public static void main(String[] args) {

        // Input string (with spaces and mixed case)
        String input = "Never Odd Or Even";

        // Remove spaces and convert to lowercase
        String processed = input.replaceAll("\\s+", "").toLowerCase();

        // Check palindrome
        boolean isPalindrome = true;
        int left = 0;
        int right = processed.length() - 1;

        while (left < right) {
            if (processed.charAt(left) != processed.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        // Output
        System.out.println("Input : " + input);
        System.out.println("Processed Input : " + processed);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}