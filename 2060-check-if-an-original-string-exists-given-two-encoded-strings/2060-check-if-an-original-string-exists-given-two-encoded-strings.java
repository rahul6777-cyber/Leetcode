
class Solution {
    byte[][][] dp;
    int offset;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        offset = Math.max(getLimit(s1), getLimit(s2)) + 1;

        dp = new byte[n + 1][m + 1][2 * offset + 1];

        return dfs(s1, s2, 0, 0, 0);
    }

    private int getLimit(String s) {
        int sum = 0;
        int i = 0;

        while (i < s.length()) {
            if (Character.isDigit(s.charAt(i))) {
                int count = 0;

                while (i < s.length() &&
                       Character.isDigit(s.charAt(i))) {
                    count++;
                    i++;
                }

                sum += 999 * ((count + 2) / 3);
            } else {
                i++;
            }
        }

        return sum;
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int d = diff + offset;

        if (dp[i][j][d] != 0) {
            return dp[i][j][d] == 1;
        }

        boolean ans = false;

        // Parse digits from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + s1.charAt(k) - '0';

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Parse digits from s2
        if (!ans && j < s2.length()
                && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + s2.charAt(k) - '0';

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Match remaining letters
        if (!ans) {
            if (diff > 0 && j < s2.length()
                    && Character.isLetter(s2.charAt(j))) {

                ans = dfs(s1, s2, i, j + 1, diff - 1);

            } else if (diff < 0 && i < s1.length()
                    && Character.isLetter(s1.charAt(i))) {

                ans = dfs(s1, s2, i + 1, j, diff + 1);

            } else if (diff == 0 && i < s1.length()
                    && j < s2.length()
                    && s1.charAt(i) == s2.charAt(j)
                    && Character.isLetter(s1.charAt(i))) {

                ans = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        dp[i][j][d] = (byte) (ans ? 1 : -1);

        return ans;
    }
}
