class PalindromeService {

    // Method that checks whether a string is a palindrome
    public boolean isPalindrome(String input) {

        if (input == null) {
            return false;
        }

        int left = 0;
        int right = input.length() - 1;

        while (left < right) {
            if (input.charAt(left) != input.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

public class UC11_PalindromeCheckerApp {

    public static void main(String[] args) {

        // Input string
        String input = "level";

        // Create service object
        PalindromeService service = new PalindromeService();

        // Use the service to check palindrome
        boolean result = service.isPalindrome(input);

        // Output
        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + result);
    }
}