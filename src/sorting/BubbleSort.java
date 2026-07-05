package sorting;

/**
 * Bubble Sort — O(n^2) comparison sort.
 * Repeatedly walks the array, swapping adjacent elements that are
 * out of order, until a full pass makes no swaps.
 */
public class BubbleSort {

    public static void sort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        int pass = 0;

        do {
            swapped = false;
            pass++;
            System.out.println("-- Pass " + pass + " --");
            for (int i = 0; i < n - pass; i++) {
                System.out.printf("Comparing index %d (%d) and index %d (%d)%n",
                        i, arr[i], i + 1, arr[i + 1]);
                if (arr[i] > arr[i + 1]) {
                    int tmp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = tmp;
                    swapped = true;
                    System.out.println("  -> swapped: " + toStr(arr));
                }
            }
        } while (swapped);

        System.out.println("Sorted: " + toStr(arr));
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
