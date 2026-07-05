package sorting;

/**
 * Merge Sort — O(n log n) divide-and-conquer sort.
 * Splits the array in half recursively, then merges sorted halves.
 */
public class MergeSort {

    public static void sort(int[] arr) {
        sort(arr, 0, arr.length - 1, 0);
    }

    private static void sort(int[] arr, int left, int right, int depth) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        indent(depth, "split " + rangeStr(arr, left, mid) + " | " + rangeStr(arr, mid + 1, right));

        sort(arr, left, mid, depth + 1);
        sort(arr, mid + 1, right, depth + 1);
        merge(arr, left, mid, right, depth);
    }

    private static void merge(int[] arr, int left, int mid, int right, int depth) {
        int[] merged = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            merged[k++] = (arr[i] <= arr[j]) ? arr[i++] : arr[j++];
        }
        while (i <= mid) merged[k++] = arr[i++];
        while (j <= right) merged[k++] = arr[j++];

        System.arraycopy(merged, 0, arr, left, merged.length);
        indent(depth, "merged -> " + rangeStr(arr, left, right));
    }

    private static String rangeStr(int[] arr, int from, int to) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = from; i <= to; i++) {
            sb.append(arr[i]);
            if (i < to) sb.append(", ");
        }
        return sb.append("]").toString();
    }

    private static void indent(int depth, String msg) {
        System.out.println("  ".repeat(depth) + msg);
    }
}
