class Solution {
    public void getAllSubset(int start, int[] nums, List<List<Integer>> ans, List<Integer> curr) {
        ans.add(new ArrayList<>(curr));
        for(int i = start;i<nums.length;i++){
            curr.add(nums[i]);
            getAllSubset(i + 1,nums, ans, curr);
            curr.remove(curr.size()-1);
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        getAllSubset(0, nums, ans, curr);
        return ans;
    }
}