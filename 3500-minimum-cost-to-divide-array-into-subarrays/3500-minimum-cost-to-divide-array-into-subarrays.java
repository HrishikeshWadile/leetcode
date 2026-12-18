class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] N = new long[n + 1], S = new long[n + 1];
        for (int i = 0; i < n; i++)
            N[i + 1] = N[i] + nums[i];  // N[i] = sum(nums[:i])
        for (int i = n - 1; i >= 0; i--)
            S[i] = S[i + 1] + cost[i];  // S[i] = sum(cost[i:])

        long[] xs = new long[n], ms = new long[n], bs = new long[n];  // y = m * x + b is the lowest one from this x
        int head = 0, size = 0;
        long dp = 0;
        for (int i = 0; i < n; i++) {
            long m = S[i], b = dp + (k - N[i]) * m, at = 0;  // start i as a line
            while (size > 0 && (at = -Math.floorDiv(bs[size - 1] - b, ms[size - 1] - m)) <= xs[size - 1])
                size--;  // the new line gets below the last one before it ever wins
            xs[size] = at;
            ms[size] = m;
            bs[size++] = b;

            long x = N[i + 1];
            while (head + 1 < size && xs[head + 1] <= x)
                head++;  // the next line has taken over
            dp = ms[head] * x + bs[head];
        }

        return dp;
    }
}