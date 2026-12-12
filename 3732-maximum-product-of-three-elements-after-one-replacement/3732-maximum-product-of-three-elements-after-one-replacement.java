class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        long t1 = Long.MIN_VALUE, t2 = Long.MIN_VALUE, t3 = Long.MIN_VALUE; // top three
        long b1 = Long.MAX_VALUE, b2 = Long.MAX_VALUE;                       // bottom two
        long a1 = 0, a2 = 0;                                                 // two largest |x|

        for (int x : nums) {
            long v = x;

            if (v > t1) {
                t3 = t2; t2 = t1; t1 = v;
            } else if (v > t2) {
                t3 = t2; t2 = v;
            } else if (v > t3) {
                t3 = v;
            }

            if (v < b1) {
                b2 = b1; b1 = v;
            } else if (v < b2) {
                b2 = v;
            }

            long av = Math.abs(v);
            if (av > a1) {
                a2 = a1; a1 = av;
            } else if (av > a2) {
                a2 = av;
            }
        }

        // Case 1: the replaced element is in the triple. Set it to ±100000 to make the product positive.
        long best = 100000L * a1 * a2;

        // Case 2: the replaced element is outside the triple (needs n >= 4).
        if (n >= 4) {
            long top = t1 * t2 * t3;
            long mixed = t1 * b1 * b2;
            best = Math.max(best, Math.max(top, mixed));
        }

        return best;
    }
}