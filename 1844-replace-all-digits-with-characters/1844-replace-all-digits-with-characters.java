class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder(s);

        for (int i = 1; i < s.length(); i = i + 2) {
            int val = s.charAt(i) - '0';
            int ascii = s.charAt(i - 1);

            sb.setCharAt(i, (char) (ascii + val));

        }

        return sb.toString();
    }
}