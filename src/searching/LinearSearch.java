package searching;

/** Linear Search — O(n). Checks each element in order. */
public class LinearSearch {

    public static int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Checking index " + i + " (" + arr[i] + ")");
            if (arr[i] == target) {
                System.out.println("Found " + target + " at index " + i);
                return i;
            }
        }
        System.out.println(target + " not found");
        return -1;
    }
}
