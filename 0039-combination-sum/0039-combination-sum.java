class Solution {
    public void getCombinations(int[] candidates, int target, int i, int sum, List<Integer> res,
            List<List<Integer>> ans) {
        if (i == candidates.length || sum > target) {
            return;
        }
        if (sum == target) {
            ans.add(new ArrayList<>(res));
            return;
        }
        //include I
        res.add(candidates[i]);
        getCombinations(candidates, target, i, sum + candidates[i], res, ans);
        res.remove(Integer.valueOf(candidates[i]));

        //do not include I
        getCombinations(candidates, target, i + 1, sum, res, ans);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> res = new ArrayList<>();

        getCombinations(candidates, target, 0, 0, res, ans);
        return ans;
    }
}