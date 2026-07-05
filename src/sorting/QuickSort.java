package sorting;

/**
 * Quick Sort — O(n log n) average, O(n^2) worst case.
 * Picks a pivot (last element), partitions around it, then recurses.
 */
public class QuickSort {

    public static void sort(int[] arr) {
        sort(arr, 0, arr.length - 1);
    }

    private static void sort(int[] arr, int low, int high) {
        if (low >= high) return;
        int pivotIndex = partition(arr, low, high);
        sort(arr, low, pivotIndex - 1);
        sort(arr, pivotIndex + 1, high);
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        System.out.println("Partitioning [" + low + ".." + high + "] pivot=" + pivot);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            System.out.println("  compare arr[" + j + "]=" + arr[j] + " with pivot=" + pivot);
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        System.out.println("  pivot settled at index " + (i + 1) + " -> " + toStr(arr));
        return i + 1;
    }

    private static void swap(int[] arr, int a, int b) {
        int tmp = arr[a];
        arr[a] = arr[b];
        arr[b] = tmp;
    }

    private static String toStr(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }
}
