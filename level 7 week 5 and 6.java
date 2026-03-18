import java.util.Scanner;

public class MultiDimArrayInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows, cols;

        System.out.print("Enter rows and columns: ");
        rows = sc.nextInt();
        cols = sc.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.err.println("Invalid input!");
            System.exit(0);
        }

        int[][] arr = new int[rows][cols];

        System.out.println("Enter elements:");
        for (int i = 0; i < arr.length; i++)
            for (int j = 0; j < arr[i].length; j++)
                arr[i][j] = sc.nextInt();

        int totalElements = rows * cols;

        System.out.println("Number of rows: " + arr.length);
        System.out.println("Number of columns: " + arr[0].length);
        System.out.println("Total elements: " + totalElements);

        sc.close();
    }
}