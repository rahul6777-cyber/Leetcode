
class Solution {
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        dp = new Boolean[n + 1][m + 1][2000];

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int offset = 1000;

        if (dp[i][j][diff + offset] != null) {
            return dp[i][j][diff + offset];
        }

        boolean ans = false;

        // Process digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length()
                    && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return dp[i][j][diff + offset] = true;
                }
            }
        }

        // Process digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length()
                    && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return dp[i][j][diff + offset] = true;
                }
            }
        }

        // Match letters
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            ans = dfs(s1, s2, i, j + 1, diff - 1);
        }
        else if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            ans = dfs(s1, s2, i + 1, j, diff + 1);
        }
        else if (diff == 0 && i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {

            ans = dfs(s1, s2, i + 1, j + 1, 0);
        }

        return dp[i][j][diff + offset] = ans;
    }
}

