import java.util.Scanner;

public class Print1ToNUsingRecursion {

    public static void print1ToN(int i, int n) {
        if (i > n) {
            return;
        }
        System.out.print(i + " ");
        print1ToN(i + 1, n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = scanner.nextInt();
        print1ToN(1, n);
        scanner.close();
    }
}
