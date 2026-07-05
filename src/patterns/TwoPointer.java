package patterns;

/**
 * Two Pointer — finds a pair in a SORTED array that sums to target in O(n),
 * by walking one pointer from the front and one from the back.
 */
public class TwoPointer {

    public static int[] findPairWithSum(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];
            System.out.println("left=" + left + " (" + arr[left] + "), right=" + right
                    + " (" + arr[right] + "), sum=" + sum);

            if (sum == target) {
                System.out.println("Found pair: " + arr[left] + " + " + arr[right] + " = " + target);
                return new int[]{left, right};
            } else if (sum < target) {
                System.out.println("  sum < target -> move left pointer right");
                left++;
            } else {
                System.out.println("  sum > target -> move right pointer left");
                right--;
            }
        }
        System.out.println("No pair found");
        return new int[]{-1, -1};
    }
}
