public class UC4_PalindromeCheckerApp {

    public static void main(String[] args) {
        String input = "radar";

        System.out.println("Input Text: " + input);
        System.out.println("Is it Palindrome? : " + palindromeCheckerTwoPointer(input));
    }

    static boolean palindromeCheckerTwoPointer(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}