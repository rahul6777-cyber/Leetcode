
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        left[0] = 1;

        int ans = 2;

        for (int i = 1; i < n; i++) {
            left[i] = (i >= 2 &&
                (long)nums[i] - nums[i - 1] ==
                (long)nums[i - 1] - nums[i - 2])
                ? left[i - 1] + 1 : 2;

            ans = Math.max(ans, left[i]);
        }

        int right = 0;

        for (int i = n - 1; i >= 0; i--) {

            if (i > 0)
                ans = Math.max(ans, left[i - 1] + 1);

            if (i + 1 < n)
                ans = Math.max(ans, right + 1);

            if (i > 0 && i + 1 < n) {
                long sum = (long) nums[i - 1] + nums[i + 1];

                if (sum % 2 == 0) {
                    long d = (nums[i + 1] - (long)nums[i - 1]) / 2;
                    int len = 3;

                    if (i > 1 &&
                        (long)nums[i - 1] - nums[i - 2] == d) {
                        len += left[i - 1] - 1;
                    }

                    if (i + 2 < n &&
                        (long)nums[i + 2] - nums[i + 1] == d) {
                        len += right - 1;
                    }

                    ans = Math.max(ans, len);
                }
            }

            if (i == n - 1) {
                right = 1;
            } else if (i + 2 < n &&
                (long)nums[i + 1] - nums[i] ==
                (long)nums[i + 2] - nums[i + 1]) {
                right++;
            } else {
                right = 2;
            }

            ans = Math.max(ans, right);
        }

        return ans;
    }
}
