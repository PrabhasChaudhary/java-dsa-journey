public class MaximumSumSubarrayK {

    public static int maxSum(int[] arr, int k) {

        int sum = 0;

        // Calculate first window
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int maxSum = sum;

        // Slide the window
        for (int i = k; i < arr.length; i++) {

            sum = sum - arr[i - k] + arr[i];

            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {1, 4, 2, 10, 23, 3};

        int k = 4;

        System.out.println(maxSum(arr, k));
    }
}