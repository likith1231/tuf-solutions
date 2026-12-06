import java.util.Scanner;

public class CheckIfStringIsPalindromeOrNot {

    public static boolean isPalindrome(String s, int start, int end) {
        if (start >= end) {
            return true;
        }
        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }
        return isPalindrome(s, start + 1, end - 1);
    }

    public static boolean isPalindrome(String s) {
        return isPalindrome(s, 0, s.length() - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        boolean result = isPalindrome(input);
        System.out.println(result ? "Yes, it is a palindrome" : "No, it is not a palindrome");
        scanner.close();
    }
}
