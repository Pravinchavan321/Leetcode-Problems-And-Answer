class Solution {
    public int minDeletion(String s, int k) {

        int strLen = s.length();

        int letterArr[] = new int[26];
        for (int i = 0; i < strLen; i++) {
            letterArr[s.charAt(i) - 'a'] += 1;

        }

        int countDistChar = 0;
        for (int i = 0; i < letterArr.length; i++) {
            if (letterArr[i] > 0) {
                countDistChar++;
            }
        }
        if (countDistChar <= k) {
            return 0;
        }
        Arrays.sort(letterArr);
        int countCharHighFreq = 0;
        for (int i = letterArr.length - 1; i >= letterArr.length - k; i--) {
            countCharHighFreq += letterArr[i];

        }
        return strLen - countCharHighFreq;

    }
}