class Solution {
    public void getAllCombinations(int[] nums, int start, List<Integer>res, List<List<Integer>> ans){
        ans.add(new ArrayList<>(res));
        for(int i = start; i < nums.length;i++){
            if(i > start && nums[i] == nums[i-1]) continue;
            res.add(nums[i]);
            getAllCombinations(nums, i + 1, res, ans);
            res.remove(res.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        Arrays.sort(nums);
        getAllCombinations(nums,0, res, ans);
        return ans;
    }
}