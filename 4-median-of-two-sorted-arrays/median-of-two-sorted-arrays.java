
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int m = nums1.length;
        int n = nums2.length;

        int total = m + n;

        if (total % 2 == 1) {
            return findKth(nums1, nums2, total / 2 + 1);
        }

        int left = findKth(nums1, nums2, total / 2);
        int right = findKth(nums1, nums2, total / 2 + 1);

        return (left + (double) right) / 2.0;
    }

    private int findKth(int[] a, int[] b, int k) {

        int i = 0;
        int j = 0;

        while (true) {

            if (i == a.length) {
                return b[j + k - 1];
            }

            if (j == b.length) {
                return a[i + k - 1];
            }

            if (k == 1) {
                return Math.min(a[i], b[j]);
            }

            int half = k / 2;

            int newI = Math.min(i + half, a.length) - 1;
            int newJ = Math.min(j + half, b.length) - 1;

            if (a[newI] <= b[newJ]) {
                k -= newI - i + 1;
                i = newI + 1;
            } else {
                k -= newJ - j + 1;
                j = newJ + 1;
            }
        }
    }
}
