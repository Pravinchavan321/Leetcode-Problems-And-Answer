
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedily cover uncovered positions
        int active = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            // Already illuminated
            if (active > 0) {
                continue;
            }

            // Install bulb at i+1 (or i at the last position)
            // It covers current position and as many
            // following positions as possible.
            int right = Math.min(n - 1, i + 2);

            count++;

            // Current position is covered immediately.
            active++;

            // Remove this bulb's coverage after right.
            diff[right + 1]--;
        }

        return count;
    }
}
