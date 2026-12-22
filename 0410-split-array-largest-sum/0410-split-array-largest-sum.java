class Solution {
    public boolean canSplitArray(int sum, int[] nums, int k){
        int i = 0;
        int currSum = 0;
        while(k > 0 && i < nums.length){
            if(nums[i] + currSum > sum){
                k--;
                if(k == 0) return false;
                currSum = nums[i];
            }else{
                currSum += nums[i];
            }
            i++;
        }
        return true ;
    }
    public int splitArray(int[] nums, int k) {
        int total = 0;
        int maxEle = 0;
        for(int n : nums){
            total += n;
            maxEle = Math.max(maxEle, n);
        }
        int s=maxEle;
        int e = total;
        int ans = 0;
        while(s<=e){
            int mid = (s + e)/2;
            if(canSplitArray(mid, nums, k)){
                e = mid - 1;
                ans = mid;
            }else{
                s = mid + 1;
            }
        }
        return ans;
    }
}