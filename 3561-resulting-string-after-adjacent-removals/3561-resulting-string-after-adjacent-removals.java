class Solution {
    public String resultingString(String s) {
        char[] st = new char[s.length()];
        int top = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (top > 0) {
                char p = st[top - 1];

                if (Math.abs(p - c) == 1 || Math.abs(p - c) == 25) {
                    top--;
                    continue;
                }
            }

            st[top++] = c;
        }

        return new String(st, 0, top);
    }
}