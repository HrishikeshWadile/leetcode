class Solution {
    public int secondHighest(String s) {
        int l = -1, sl = -1, n = s.length(), c;
        for (int i = 0; i < n; i++) {
            c = s.charAt(i) - '0';
            if (c < 10) {
                if (c > l) {
                    sl = l;
                    l = c;
                } else if (c > sl && c < l) {
                    sl = c;
                }
            }
        }
        return sl;
    }
}