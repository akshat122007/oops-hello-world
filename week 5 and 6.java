import java.util.Scanner;

public class ArrayBasics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Variable declaration
        int size;

        // Input validation
        System.out.print("Enter size of array: ");
        size = sc.nextInt();

        if (size <= 0) {
            System.err.println("Invalid size! Exiting program.");
            System.exit(0);
        }

        int[] arr = new int[size];

        // Taking input
        System.out.println("Enter array elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Displaying array
        System.out.println("Array elements are:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Index " + i + ": " + arr[i]);
        }

        // Modifying array
        System.out.print("Enter index to modify: ");
        int index = sc.nextInt();

        if (index < 0 || index >= arr.length) {
            System.err.println("Invalid index! Exiting program.");
            System.exit(0);
        }

        System.out.print("Enter new value: ");
        arr[index] = sc.nextInt();

        // Display updated array
        System.out.println("Updated Array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        sc.close();
    }
}