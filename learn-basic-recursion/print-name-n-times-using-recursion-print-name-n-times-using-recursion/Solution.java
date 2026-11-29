import java.util.Scanner;

public class PrintNameNTimesUsingRecursion {

    static void printName(String name, int counter, int n) {
        if (counter > n) {
            return;
        }
        System.out.println(name);
        printName(name, counter + 1, n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter N: ");
        int n = scanner.nextInt();
        printName(name, 1, n);
        scanner.close();
    }
}
