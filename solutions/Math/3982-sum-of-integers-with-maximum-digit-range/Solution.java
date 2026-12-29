class Solution {
    public int maxDigitRange(int[] nums) {

        int maxRange = -1;

        for (int num : nums) {
            int range = digitRange(num);
            if (range > maxRange) {
                maxRange = range;
            }
        }

        int sum = 0;

        for (int num : nums) {
            if (digitRange(num) == maxRange) {
                sum += num;
            }
        }

        return sum;
    }

    public int digitRange(int num) {
        int max = 0;
        int min = 9;

        while (num > 0) {
            int digit = num % 10;

            if (digit > max) max = digit;
            if (digit < min) min = digit;

            num = num / 10;
        }

        return max - min;
    }
}