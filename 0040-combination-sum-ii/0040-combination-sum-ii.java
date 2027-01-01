class Solution {
    public void getCombinations(int[] can, int target, int i, List<List<Integer>> ans, List<Integer> res) {

        if (target == 0) {
            ans.add(new ArrayList<>(res));
            return;
        }

        if (i == can.length || target < 0) {
            return;
        }
        //include
        res.add(can[i]);
        getCombinations(can, target - can[i], i + 1, ans, res);
        res.remove(res.size() - 1);
        //instead of waiting for the duplicates to occur, remove the existence.
        int next = i + 1;
        while(next < can.length && can[i] == can[next]) next ++;
        getCombinations(can, target, next, ans, res);

    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        getCombinations(candidates, target, 0, ans, res);
        
        return ans;
    }
}