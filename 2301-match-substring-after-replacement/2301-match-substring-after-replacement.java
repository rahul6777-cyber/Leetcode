
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            can[i][i] = true;
        }

        for (char[] p : mappings) {
            can[p[0]][p[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m &&
                   can[sub.charAt(j)][s.charAt(i + j)]) {
                j++;
            }

            if (j == m) {
                return true;
            }
        }

        return false;
    }
}
