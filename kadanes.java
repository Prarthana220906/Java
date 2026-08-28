public class kadanes {
    public static int kadane(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int currentMax = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentMax = Math.max(arr[i], currentMax + arr[i]);
            maxSum = Math.max(maxSum, currentMax);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        // critical edge case: all negative numbers
        System.out.print(kadanes.kadane(new int[] {-1, -2, -3, -4, -5}));
    }
}