package pradeepshah.SpringProject.demo.DSA.twoPointer;

/**
 * Problem:
 * Count all contiguous subarrays whose product < k.
 *
 * Input: [10, 5, 2, 6], k = 100
 * Output: 8
 */
class subbarrayProduct {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0;

        int left = 0, count = 0;
        long product = 1;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                // Every subarray containing this zero is valid
                count += (right - left + 1);
                // reset the window
                product = 1;
                left = right + 1;
                continue;
            }

            product *= nums[right];
            while (product >= k && left <= right) {
                product /= nums[left];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
