class Solution {
    public int longestOnes(int[] nums, int k) {
        int cntZero = 0;
        int start = -1;
        int ans = 0;
        int i = 0;
        while (i < nums.length) {
            if (nums[i] == 0) {
                cntZero++;
            }
            if (cntZero > k) {
                start++;
                while (nums[start] != 0)
                    start++;
                cntZero--;
            }
            ans = Math.max(ans, i - start);
            i++;
        }

        return ans;
    }
}