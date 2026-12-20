//(1)
// class Solution {
//     public long subArrayRanges(int[] nums) {
//         long ans = 0;
//         for (int i = 0; i < nums.length; i++) {
//             for (int j = i + 1; j < nums.length; j++) {
//                 var stats = Arrays.stream(nums, i, j + 1).summaryStatistics();
//                 ans += (long) stats.getMax() - stats.getMin();
//             }
//         }

//         return ans;
//     }
// }

//(2)
// class Solution {
//     public long subArrayRanges(int[] nums) {
//         long ans = 0;
//         for (int i = 0; i < nums.length; i++) {
//             long lo = nums[i], hi = nums[i];
//             for (int j = i + 1; j < nums.length; j++) {
//                 lo = Math.min(lo, nums[j]);
//                 hi = Math.max(hi, nums[j]);
//                 ans += hi - lo;
//             }
//         }

//         return ans;
//     }
// }

//(3)
// class Solution {
//     public long subArrayRanges(int[] nums) {
//         return maxima(nums) + maxima(Arrays.stream(nums).map(x -> -x).toArray());
//     }

//     private long maxima(int[] nums) { // the sum of max over all subarrays
//         int n = nums.length, top = 0;
//         int[] stack = new int[n + 2]; // indices, their values go down
//         stack[0] = -1;
//         long total = 0;
//         for (int r = 0; r <= n; r++) {
//             while (top > 0 && (r == n || nums[stack[top]] <= nums[r])) {
//                 int i = stack[top--], l = stack[top];
//                 total += (long) nums[i] * (i - l) * (r - i); // nums[i] is the max between l and r
//             }
//             stack[++top] = r;
//         }
//         return total;
//     }
// }

//(4)
class Solution {
    private record Group(long value, int count) {
    } // how many starts have this value as their max / min

    public long subArrayRanges(int[] nums) {
        long ans = 0, cur = 0; // cur: the sum of ranges of all subarrays that end here
        Deque<Group> highs = new ArrayDeque<>(), lows = new ArrayDeque<>();
        for (long x : nums) {
            int cnt = 1;
            while (!highs.isEmpty() && highs.peek().value() <= x) {
                Group g = highs.pop();
                cur += (x - g.value()) * g.count(); // for these starts the max grows to x
                cnt += g.count();
            }
            highs.push(new Group(x, cnt));

            cnt = 1;
            while (!lows.isEmpty() && lows.peek().value() >= x) {
                Group g = lows.pop();
                cur += (g.value() - x) * g.count(); // for these starts the min drops to x
                cnt += g.count();
            }
            lows.push(new Group(x, cnt));

            ans += cur;
        }

        return ans;
    }
}