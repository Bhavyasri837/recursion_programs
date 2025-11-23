import java.util.*;
public class string_palindrome_using_recursion {

    public static boolean palindrome(String str, int start, int end) {
        // Base case: reached or crossed middle → palindrome
        if (start >= end) {
            return true;
        }

        // Characters mismatch → not a palindrome
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        // Recursive call: move inward
        return palindrome(str, start + 1, end - 1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        if (palindrome(str, 0, str.length() - 1)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sc.close();
    }
}
