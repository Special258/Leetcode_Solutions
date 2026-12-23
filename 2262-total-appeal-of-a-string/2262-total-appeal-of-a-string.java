class Solution {
    public long appealSum(String s) {
        long n = s.length();
        long total = n * (n + 1) / 2;
        long[] last = new long[26];
        long[] bad = new long[26];
        Arrays.fill(last, -1);

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            long gap = i - last[c] - 1;
            bad[c] += gap * (gap + 1) / 2;
            last[c] = i;
        }

        long ans = 0;
        for (int c = 0; c < 26; c++) {
            long gap = n - last[c] - 1;
            bad[c] += gap * (gap + 1) / 2;
            ans += total - bad[c];
        }
        return ans;
    }
}