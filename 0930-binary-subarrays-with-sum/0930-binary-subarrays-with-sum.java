class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int totalCnt = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            nums[i] = sum;
            if(sum == goal){
                totalCnt ++;
            }
            int freq = map.getOrDefault(sum- goal,0);
            totalCnt += freq;
            map.merge(sum, 1, Integer::sum);
        }
        return totalCnt;
    }
}