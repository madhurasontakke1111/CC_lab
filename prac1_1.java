
import java.util.Scanner;

public class prac1_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int xor = 0;

        for (int i = 0; i < n; i++) {
            xor = xor ^ arr[i];
        }

        int bit = xor & (-xor);

        int num1 = 0, num2 = 0;

        for (int i = 0; i < n; i++) {
            if ((arr[i] & bit) != 0) {
                num1 = num1 ^ arr[i];
            } else {
                num2 = num2 ^ arr[i];
            }
        }

        System.out.println("Unique elements are: "
                           + num1 + " and " + num2);

        sc.close();
    }
}
