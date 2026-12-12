import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        // Case 1: the replaced element is in the triple.
        // Two largest absolute values; the replaced value's sign is chosen to make the product positive.
        long a1 = 0, a2 = 0;
        for (int x : nums) {
            long ax = Math.abs((long) x);
            if (ax > a1) {
                a2 = a1;
                a1 = ax;
            } else if (ax > a2) {
                a2 = ax;
            }
        }
        long best = 100000L * a1 * a2;

        // Case 2: the replaced element is outside the triple (needs at least 4 elements).
        if (n >= 4) {
            int[] s = nums.clone();
            Arrays.sort(s);
            long top = (long) s[n - 1] * s[n - 2] * s[n - 3];
            long mixed = (long) s[0] * s[1] * s[n - 1];
            best = Math.max(best, Math.max(top, mixed));
        }

        return best;
    }
}