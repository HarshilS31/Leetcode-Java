class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
        }
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }
        int maxLen = Math.max(right[1] + 1, left[n - 2] + 1);
        for (int i = 1; i < n - 1; i++) {
            maxLen = Math.max(maxLen, Math.max(left[i - 1] + 1, right[i + 1] + 1));
            if (nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return maxLen;
    }
}