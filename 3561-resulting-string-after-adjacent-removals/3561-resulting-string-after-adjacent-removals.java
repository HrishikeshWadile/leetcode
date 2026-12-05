class Solution {
    public String resultingString(String s) {
        int n = s.length();
        char[] arr = new char[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            char curr = s.charAt(i);

            if (top >= 0) {
                int diff = Math.abs(arr[top] - curr);

                if (diff == 1 || diff == 25) {
                    top--;
                    continue;
                }
            }

            arr[++top] = curr;
        }

        return new String(arr, 0, top + 1);
    }
}