class Solution {
    public int flipLights(int n, int presses) {
        int[][] dp = {
                { 0, 1, 1, 1 },
                { 0, 2, 3, 4 },
                { 0, 2, 4, 7 },
                { 0, 2, 4, 8 }
        };

        n = Math.min(n, 3);
        presses = Math.min(presses, 3);

        return dp[presses][n];
    }
}