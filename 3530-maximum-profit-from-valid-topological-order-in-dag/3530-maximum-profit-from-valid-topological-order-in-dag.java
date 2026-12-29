
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;
        long[] dp = new long[total];

        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        int[] prereq = new int[n];

        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0)
                    continue;

                if ((mask & prereq[i]) != prereq[i])
                    continue;

                int newMask = mask | (1 << i);

                long profit = dp[mask] + (long) score[i] * pos;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return (int) dp[total - 1];
    }
}
