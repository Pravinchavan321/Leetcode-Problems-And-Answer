//(1)

// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {

//         Map<Integer, Integer> hashMap = new HashMap<>();
//         int numsLen = nums.length;
//         int operationsLen = operations.length;
//         for (int i = 0; i < numsLen; i++) {
//             hashMap.put(nums[i], i);
//         }

//         for (int i = 0; i < operationsLen; i++) {
//             int idx = hashMap.get(operations[i][0]);
//             nums[idx] = operations[i][1];
//             hashMap.remove(operations[i][0]);
//             hashMap.put(operations[i][1], idx);
//         }

//         return nums;

//     }
// }

//(2)

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[1_000_001];
        for (int i = 0; i < nums.length; i++) {
            pos[nums[i]] = i;
        }
        for (int[] op : operations) {
            int i = pos[op[0]];
            nums[i] = op[1];
            pos[op[1]] = i;
        }
        return nums;
    }
}