
class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long ans = 0;
        long curr = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            curr += i + 1 - last[c];
            ans += curr;

            last[c] = i + 1;
        }

        return ans;
    }
}
