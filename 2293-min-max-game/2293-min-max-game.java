class Solution {
    public int minMaxGame(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        int[] a = new int[nums.length / 2];
        boolean b = true;
        for (int i = 0; i < nums.length; i += 2) {
            if (b) {
                a[i / 2] = Math.min(nums[i], nums[i + 1]);
                b = false;
            }
            else {
                a[i / 2] = Math.max(nums[i], nums[i + 1]);
                b = true;
            }
        }
        return minMaxGame(a);
    }
}