import java.util.Arrays;

public class MoveZerosToEnd {
    public static void moveZeros(int[] arr) {
        int insertPos = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[insertPos];
                arr[insertPos] = arr[i];
                arr[i] = temp;
                insertPos++;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        moveZeros(arr);
        System.out.println(Arrays.toString(arr));

        int[] arr2 = {0, 0, 1};
        moveZeros(arr2);
        System.out.println(Arrays.toString(arr2));

        int[] arr3 = {1, 2, 3};
        moveZeros(arr3);
        System.out.println(Arrays.toString(arr3));
    }
}
