class Solution {
    public int uniqueXorTriplets(int[] nums) {
        final int MAX = 2048;

        boolean[] seen = new boolean[MAX];
        boolean[] pair = new boolean[MAX];

        // XOR of every pair (i <= j)
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                pair[nums[i] ^ nums[j]] = true;
            }
        }

        // XOR every pair-result with every element
        for (int x = 0; x < MAX; x++) {
            if (!pair[x]) continue;

            for (int num : nums) {
                seen[x ^ num] = true;
            }
        }

        int ans = 0;
        for (boolean b : seen) {
            if (b) ans++;
        }

        return ans;
    }
}