import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input: Number of terms\n");
        int n = scanner.nextInt();

        int t1 = 0, t2 = 1;

        System.out.print("Output: ");
        for (int i = 1; i <= n; ++i) {
            System.out.print(t1 + " ");

            int sum = t1 + t2;
            t1 = t2;
            t2 = sum;
        }
        
        System.out.println();
        scanner.close();
    }
}