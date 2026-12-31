class Solution {
    public int longestSubarray(int[] nums) {
        int k = 1, j = 0, l = 1, m = 1;

        for (int i = 1; i < nums.length; i++) {
            boolean ordered = nums[i] >= nums[i - 1];
            int n = ordered ? m + 1 : 2;

            if (i >= 2 && nums[i] >= nums[i - 2]) {
                n = Math.max(n, j + 2);
            }

            k = Math.max(k, Math.max(l + 1, n));
            j = l;
            l = ordered ? l + 1 : 1;
            m = n;
        }

        return k;
    }
}