import java.util.HashMap;
import java.util.Map;

public class HighestOccurringElementInAnArray {
    public static int findHighestOccurringElement(int[] arr) {
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        int maxFreq = 0;
        int result = arr[0];
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();
            if (value > maxFreq || (value == maxFreq && key < result)) {
                maxFreq = value;
                result = key;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 5, 4, 3, 4};
        int highest = findHighestOccurringElement(arr);
        System.out.println("Highest occurring element: " + highest);
    }
}
