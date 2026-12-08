import java.util.Scanner;

public class BasicHashing {

    private int[] hashArray;

    public BasicHashing(int[] arr) {
        int maxVal = 0;
        for (int num : arr) {
            if (num > maxVal) {
                maxVal = num;
            }
        }
        hashArray = new int[maxVal + 1];
        for (int num : arr) {
            hashArray[num]++;
        }
    }

    public int getFrequency(int num) {
        if (num < 0 || num >= hashArray.length) {
            return 0;
        }
        return hashArray[num];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        BasicHashing hashing = new BasicHashing(arr);

        int q = scanner.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int query = scanner.nextInt();
            sb.append(hashing.getFrequency(query)).append("\n");
        }
        System.out.print(sb);

        scanner.close();
    }
}
