class Solution {
    public int firstMatchingIndex(String s) {
        char[] a = s.toCharArray();
        int n = a.length;

        for (int i = 0, j = n - 1; i <= j; i++, j--) {
            if (a[i] == a[j]) {
                return i;
            }
        }

        return -1;
    }
}