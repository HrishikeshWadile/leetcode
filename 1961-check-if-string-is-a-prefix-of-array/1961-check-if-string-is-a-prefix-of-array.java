class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0, k = 0, n = s.length(), n1 = words.length;

        if (n1 == 0) return false;

        int n2 = words[j].length();

        for (int i = 0; i < n; i++) {

            if (j == n1) return false;

            if (s.charAt(i) != words[j].charAt(k)) {
                return false;
            }

            k++;

            if (k == n2) {
                j++;
                k = 0;

                if (i == n - 1) return true;

                if (j == n1) return false;

                n2 = words[j].length();
            }
        }

        return false;
    }
}