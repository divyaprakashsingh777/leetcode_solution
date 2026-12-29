
class Solution {
    public double extremumRatioSum(int[] nums) {

        double ans = 0;

        for (int i = 0; i < nums.length; i++) {

            int mn = nums[i];
            int mx = nums[i];

            for (int j = i; j < nums.length; j++) {

                mn = Math.min(mn, nums[j]);
                mx = Math.max(mx, nums[j]);

                ans += (double) mx / mn;
            }
        }

        return ans;
    }
}
