
//(1)

// class Solution {
//     public int minimumAverageDifference(int[] nums) {

//         int n = nums.length;
//         long[] prefixSum = new long[n]; // Changed from int[] to long[]

//         for (int i = 0; i < n; i++) {
//             if (i == 0) {
//                 prefixSum[i] = nums[i];
//             } else {
//                 prefixSum[i] = prefixSum[i - 1] + nums[i];
//             }
//         }

//         long minAvgDiff = Long.MAX_VALUE; // Changed from int to long
//         int minAvgDiffIdx = 0;

//         for (int i = 0; i < n; i++) {
//             long avgDiff = 0; // Changed from int to long
//             if (i == n - 1) {
//                 avgDiff = prefixSum[i] / n;
//             } else {
//                 avgDiff = Math.abs((prefixSum[i] / (i + 1)) - ((prefixSum[n - 1] - prefixSum[i]) / (n - i - 1)));
//             }

//             if (avgDiff < minAvgDiff) {
//                 minAvgDiff = avgDiff;
//                 minAvgDiffIdx = i;
//             }
//         }

//         return minAvgDiffIdx;
//     }
// }

//(2)

class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate total sum
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        // Step 2: Initialize variables
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        // Step 3: Traverse array
        for (int i = 0; i < n; i++) {

            leftSum += nums[i];

            // Step 4: Left average
            long leftAvg = leftSum / (i + 1);

            // Step 5: Right average
            long rightAvg = 0;

            if (i != n - 1) {
                long rightSum = totalSum - leftSum;
                rightAvg = rightSum / (n - i - 1);
            }

            // Step 6: Difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Step 7: Update minimum
            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}