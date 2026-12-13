class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] rs = s.toCharArray();

        for (int i = 0; i + 1 < n; i += 2) {
            rs[i + 1] = (char) (rs[i] + (rs[i + 1] - '0'));
        }

        return new String(rs);
    }
}