
class Solution {
    public long maxProduct(int[] nums) {

        int fm = Math.max(Math.abs(nums[0]), Math.abs(nums[1]));
        int sm = Math.min(Math.abs(nums[0]), Math.abs(nums[1]));

        int n = nums.length;

        for (int i = 2; i < n; i++) {

            int c = Math.abs(nums[i]);

            if (c > fm) {
                sm = fm;
                fm = c;
            } 
            else if (c > sm) {
                sm = c;
            }
        }

        return 100000L * fm * sm;
    }
}
