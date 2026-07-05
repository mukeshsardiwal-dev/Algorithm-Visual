package searching;

/** Binary Search — O(log n). Requires a sorted array. */
public class BinarySearch {

    public static int search(int[] arr, int target) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            System.out.println("low=" + low + " high=" + high + " mid=" + mid + " (" + arr[mid] + ")");

            if (arr[mid] == target) {
                System.out.println("Found " + target + " at index " + mid);
                return mid;
            } else if (arr[mid] < target) {
                System.out.println("  " + arr[mid] + " < " + target + " -> search right half");
                low = mid + 1;
            } else {
                System.out.println("  " + arr[mid] + " > " + target + " -> search left half");
                high = mid - 1;
            }
        }
        System.out.println(target + " not found");
        return -1;
    }
}
