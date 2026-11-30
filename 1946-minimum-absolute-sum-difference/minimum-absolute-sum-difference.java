
class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {

        int n = nums1.length;
        int MOD = 1_000_000_007;

        int[] sorted = nums1.clone();
        Arrays.sort(sorted);

        long sum = 0;
        int maxReduction = 0;

        for (int i = 0; i < n; i++) {

            int original = Math.abs(nums1[i] - nums2[i]);

            sum += original;

            // Find the closest element in sorted nums1
            int target = nums2[i];

            int index = Arrays.binarySearch(sorted, target);

            if (index < 0) {
                index = -index - 1;
            }

            // Check the element just greater than or equal to target
            if (index < n) {
                int newDiff = Math.abs(sorted[index] - target);
                maxReduction = Math.max(maxReduction, original - newDiff);
            }

            // Check the element just smaller than target
            if (index > 0) {
                int newDiff = Math.abs(sorted[index - 1] - target);
                maxReduction = Math.max(maxReduction, original - newDiff);
            }
        }

        return (int)((sum - maxReduction) % MOD);
    }
}