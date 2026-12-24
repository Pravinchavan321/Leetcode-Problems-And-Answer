//(1) TLE
// class Solution {

//     public int bulbSwitch(int n) {

//         boolean[] bulbs = new boolean[n];

//         for (int i = 1; i <= n; i++) {
//             for (int j = i; j <= n; j += i) {
//                 bulbs[j - 1] = !bulbs[j - 1];
//             }
//         }

//         int count = 0;

//         for (int i = 0; i < n; i++) {
//             if (bulbs[i]) {
//                 count++;
//             }
//         }

//         return count;
//     }
// }

//(2)
class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}