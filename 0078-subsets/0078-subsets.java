class Solution {
    public void getAllSubset(int i, int[] nums, List<List<Integer>> ans, List<Integer> curr) {
        if (i == nums.length) {
            ans.add(new ArrayList(curr));
            return;
        }
        curr.add(nums[i]);
        getAllSubset(i + 1, nums, ans, curr);
        curr.remove(Integer.valueOf(nums[i]));

        //not include
        getAllSubset(i + 1, nums, ans, curr);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        getAllSubset(0, nums, ans, curr);
        return ans;
    }
}