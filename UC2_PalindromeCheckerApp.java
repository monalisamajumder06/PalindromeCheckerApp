public class UC2_PalindromeCheckerApp {

    public static void main(String[] args) {
        String input = "madam";

        System.out.println("Input Text: " + input);
        System.out.println("Is it Palindrome? " + palindromeCheckerSimple(input));
    }

    static boolean palindromeCheckerSimple(String s) {
        int i = 0, j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}