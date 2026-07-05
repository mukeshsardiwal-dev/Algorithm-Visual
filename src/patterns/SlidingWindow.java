package patterns;

/**
 * Sliding Window — finds the maximum sum of any contiguous subarray
 * of size k in O(n), reusing the running sum instead of recomputing it.
 */
public class SlidingWindow {

    public static int maxSubarraySum(int[] arr, int k) {
        int windowSum = 0;
        for (int i = 0; i < k; i++) windowSum += arr[i];

        int maxSum = windowSum;
        System.out.println("Initial window [0.." + (k - 1) + "] sum=" + windowSum);

        for (int end = k; end < arr.length; end++) {
            int start = end - k;
            windowSum += arr[end] - arr[start];
            System.out.println("Slide: drop arr[" + start + "]=" + arr[start]
                    + ", add arr[" + end + "]=" + arr[end] + " -> window sum=" + windowSum);
            maxSum = Math.max(maxSum, windowSum);
        }

        System.out.println("Max window sum: " + maxSum);
        return maxSum;
    }
}
