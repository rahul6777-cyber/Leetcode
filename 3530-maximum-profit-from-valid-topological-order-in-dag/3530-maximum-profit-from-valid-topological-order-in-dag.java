
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int size = 1 << n;
        long[] dp = new long[size];

        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        int[] pre = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        for (int mask = 0; mask < size; mask++) {

            long curr = dp[mask];

            if (curr == Long.MIN_VALUE) continue;

            int pos = Integer.bitCount(mask) + 1;

            int available = 0;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 &&
                    (mask & pre[i]) == pre[i]) {

                    available |= (1 << i);
                }
            }

            while (available != 0) {

                int bit = available & -available;
                available ^= bit;

                int i = Integer.numberOfTrailingZeros(bit);

                int next = mask | bit;

                long val = curr + (long) score[i] * pos;

                if (val > dp[next]) {
                    dp[next] = val;
                }
            }
        }

        return (int) dp[size - 1];
    }
}
