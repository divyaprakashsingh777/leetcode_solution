class Solution {
    private static final long LIMIT = 1000001L;

    public String smallestPalindrome(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        char middle = 0;

        for (int i = 0; i < 26; i++) {
            if ((freq[i] & 1) == 1) {
                middle = (char) ('a' + i);
                freq[i]--;
                break;
            }
        }

        int[] half = new int[26];
        int len = 0;

        for (int i = 0; i < 26; i++) {
            half[i] = freq[i] / 2;
            len += half[i];
        }

        if (countWays(half, len) < k) {
            return "";
        }

        StringBuilder left = new StringBuilder();

        while (len > 0) {

            for (int ch = 0; ch < 26; ch++) {

                if (half[ch] == 0) continue;

                half[ch]--;

                long ways = countWays(half, len - 1);

                if (ways >= k) {
                    left.append((char) ('a' + ch));
                    len--;
                    break;
                }

                k -= ways;
                half[ch]++;
            }
        }

        StringBuilder ans = new StringBuilder();

        ans.append(left);

        if (middle != 0) {
            ans.append(middle);
        }

        ans.append(new StringBuilder(left).reverse());

        return ans.toString();
    }

    private long countWays(int[] cnt, int total) {

        long res = 1;

        int remain = total;

        for (int x : cnt) {

            if (x == 0) continue;

            res *= combination(remain, x);

            if (res > LIMIT) {
                return LIMIT;
            }

            remain -= x;
        }

        return res;
    }

    private long combination(int n, int r) {

        if (r > n - r) {
            r = n - r;
        }

        long ans = 1;

        for (int i = 1; i <= r; i++) {

            ans = ans * (n - r + i) / i;

            if (ans > LIMIT) {
                return LIMIT;
            }
        }

        return ans;
    }
}