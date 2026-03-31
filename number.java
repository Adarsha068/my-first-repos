import java.util.ArrayList;
import java.util.Scanner;

public class OddNumberProgram {

    // Method to get range from user
    public static int[] getRange(Scanner sc) {
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        return new int[]{start, end};
    }

    // Method to find odd numbers
    public static ArrayList<Integer> findOddNumbers(int start, int end) {
        ArrayList<Integer> oddList = new ArrayList<>();

        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) {
                oddList.add(i);
            }
        }
        return oddList;
    }

    // Display odd numbers
    public static void displayOddNumbers(ArrayList<Integer> list) {
        System.out.println("\nOdd Numbers:");
        for (int num : list) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Count odd numbers
    public static void countOddNumbers(ArrayList<Integer> list) {
        System.out.println("Total Odd Numbers: " + list.size());
    }

    // Sum of odd numbers
    public static void sumOddNumbers(ArrayList<Integer> list) {
        int sum = 0;
        for (int num : list) {
            sum += num;
        }
        System.out.println("Sum of Odd Numbers: " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Odd Number Generator (Java) ===");

        int[] range = getRange(sc);
        int start = range[0];
        int end = range[1];

        if (start > end) {
            System.out.println("Invalid range! Start should be less than end.");
        } else {
            ArrayList<Integer> oddNumbers = findOddNumbers(start, end);

            if (oddNumbers.isEmpty()) {
                System.out.println("No odd numbers found in this range.");
            } else {
                displayOddNumbers(oddNumbers);
                countOddNumbers(oddNumbers);
                sumOddNumbers(oddNumbers);
            }
        }

        sc.close();
    }
}
