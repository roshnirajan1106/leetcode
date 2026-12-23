class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        if(m > n){
            return findMedianSortedArrays(nums2, nums1);
        }
        int k = (m + n -1)/ 2 +1;
        boolean isOdd = ( m + n ) % 2 != 0;
        int s = Math.max(0,k - n);
        int e = Math.min(m, k);
        while(s<=e){
            int cut1 = (s+e)/2;
            int cut2 = k - cut1;

            int l1 = cut1 == 0 ? Integer.MIN_VALUE : nums1[cut1-1];
            int l2 = cut2 == 0 ? Integer.MIN_VALUE : nums2[cut2-1];

            int r1 = cut1 == m ? Integer.MAX_VALUE : nums1[cut1];
            int r2 = cut2 == n ? Integer.MAX_VALUE : nums2[cut2];

            if(l1 <= r2 && l2 <= r1){
                if(isOdd){
                    return Math.max(l1,l2);
                }else{
                    double ans = (double)(Math.max(l1,l2) + Math.min(r1,r2)) / 2;
                    return ans;
                }
            }
            if(l1 > r2){
                e= cut1 -1;
            }else{
                s = cut1 + 1;
            }
        }
        return -1;
    }
}