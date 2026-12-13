import java.util.Arrays;

public class LeftRotateArrayByKPlaces {

    public static void leftRotate(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;
        k = k % n;
        if (k < 0) k += n;
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        leftRotate(arr, k);
        System.out.println(Arrays.toString(arr));

        int[] arr2 = {1, 2, 3};
        int k2 = 10;
        leftRotate(arr2, k2);
        System.out.println(Arrays.toString(arr2));
    }
}
