import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        long[] dp = new long[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                if ((mask & bit) != 0) {
                    continue;
                }

                if ((pre[i] & mask) == pre[i]) {

                    int newMask = mask | bit;

                    long newProfit = dp[mask] + (long) score[i] * pos;

                    dp[newMask] = Math.max(dp[newMask], newProfit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}