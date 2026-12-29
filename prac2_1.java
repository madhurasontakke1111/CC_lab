
import java.util.Scanner;

public class prac2_1 {

    static int maxCircularSubarraySum(int[] arr, int n) {

        int totalSum = 0;

        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;

        int currentMax = 0;
        int currentMin = 0;

        for (int i = 0; i < n; i++) {

            totalSum += arr[i];

            // Maximum subarray
            currentMax += arr[i];

            if (currentMax > maxSum)
                maxSum = currentMax;

            if (currentMax < 0)
                currentMax = 0;

            // Minimum subarray
            currentMin += arr[i];

            if (currentMin < minSum)
                minSum = currentMin;

            if (currentMin > 0)
                currentMin = 0;
        }

        // Handle all-negative array
        if (maxSum < 0)
            return maxSum;

        int circularSum = totalSum - minSum;

        return Math.max(maxSum, circularSum);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = maxCircularSubarraySum(arr, n);

        System.out.println(
            "Maximum Circular Subarray Sum = " + result
        );

        sc.close();
    }
}
