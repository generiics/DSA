class Solution {
    public int numTriplets(int[] nums1, int[] nums2) {
        int count = 0;
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                for (int k = j + 1; k < nums2.length; k++) {
                    long a = (long) nums1[i] * nums1[i];
                    long b = (long) nums2[j] * nums2[k];
                    if (a == b) {
                        count++;
                    }
                }
            }
        }
        for (int i = 0; i < nums2.length; i++) {
            for (int j = 0; j < nums1.length; j++) {
                for (int k = j + 1; k < nums1.length; k++) {

                    long a = (long) nums2[i] * nums2[i];
                    long b = (long) nums1[j] * nums1[k];

                    if (a == b) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}