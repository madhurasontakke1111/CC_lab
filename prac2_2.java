
import java.util.Scanner;

public class prac2_2 {

    static char[] result = new char[100];

    static void generateParentheses(
        int open, int close, int n, int pos
    ) {

        // Base condition
        if (pos == 2 * n) {

            System.out.println(new String(result, 0, pos));

            return;
        }

        // Add opening bracket
        if (open < n) {

            result[pos] = '(';

            generateParentheses(
                open + 1, close, n, pos + 1
            );
        }

        // Add closing bracket
        if (close < open) {

            result[pos] = ')';

            generateParentheses(
                open, close + 1, n, pos + 1
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of pairs: ");

        int n = sc.nextInt();

        if (n < 1 || n > 49) {

            System.out.println("Enter n between 1 and 49");

            sc.close();
            return;
        }

        System.out.println(
            "Valid Parentheses Combinations:"
        );

        generateParentheses(0, 0, n, 0);

        sc.close();
    }
}
