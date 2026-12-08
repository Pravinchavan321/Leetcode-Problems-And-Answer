class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long[] prefixSum = new long[n]; // Changed from int[] to long[]

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                prefixSum[i] = nums[i];
            } else {
                prefixSum[i] = prefixSum[i - 1] + nums[i];
            }
        }

        long minAvgDiff = Long.MAX_VALUE; // Changed from int to long
        int minAvgDiffIdx = 0;

        for (int i = 0; i < n; i++) {
            long avgDiff = 0; // Changed from int to long
            if (i == n - 1) {
                avgDiff = prefixSum[i] / n;
            } else {
                avgDiff = Math.abs((prefixSum[i] / (i + 1)) - ((prefixSum[n - 1] - prefixSum[i]) / (n - i - 1)));
            }

            if (avgDiff < minAvgDiff) {
                minAvgDiff = avgDiff;
                minAvgDiffIdx = i;
            }
        }

        return minAvgDiffIdx;
    }
}