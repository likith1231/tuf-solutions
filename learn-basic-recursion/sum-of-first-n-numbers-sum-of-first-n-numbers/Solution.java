import java.util.Scanner;

public class SumOfFirstNNumbers {

    public static int sumOfN(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sumOfN(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = scanner.nextInt();
        int result = sumOfN(n);
        System.out.println("Sum of first " + n + " numbers is: " + result);
        scanner.close();
    }
}
