class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer, Integer> hashMap = new HashMap<>();
        int numsLen = nums.length;
        int operationsLen = operations.length;
        for (int i = 0; i < numsLen; i++) {
            hashMap.put(nums[i], i);
        }

        for (int i = 0; i < operationsLen; i++) {
            int idx = hashMap.get(operations[i][0]);
            nums[idx] = operations[i][1];
            hashMap.remove(operations[i][0]);
            hashMap.put(operations[i][1], idx);
        }

        return nums;

    }
}