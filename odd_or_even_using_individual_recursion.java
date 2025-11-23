import java.util.*;
public class odd_or_even_using_individual_recursion {
    public static boolean isEven(int n) {
        if (n == 0) {
            return true;    // base case: 0 is even
        } else if (n == 1) {
            return false;   // base case: 1 is odd
        } else if (n < 0) {
            return isEven(-n); // handle negative numbers
        }
        return isEven(n - 2);  // single recursive call → individual recursion
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isEven(n)) {
            System.out.println(n + " is even.");
        } else {
            System.out.println(n + " is odd.");
        }
    }
}

