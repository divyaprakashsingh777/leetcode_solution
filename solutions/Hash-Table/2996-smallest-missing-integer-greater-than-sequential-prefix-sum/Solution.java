class Solution {
    public int missingInteger(int[] nums) {
        int a = nums.length;
        int arr[] = new int[a];
        arr[0] = nums[0];
        int b = nums[0];
        if (a <= 1)
            return b + 1;
        for (int i = 1; i < a; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                arr[i] = nums[i] + arr[i - 1];
                b = arr[i];

            } else {
                break;
            }
        }
        while (checks(nums, b)) {
            b++;
        }

        return b;
    }

    private Boolean checks(int[] nums, int b) {
        Boolean check = false;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == b) {
                check = true;
            }
        }
        return check;
    }
}