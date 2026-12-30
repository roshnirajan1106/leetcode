class Solution {
    public void generateString(List<String> ans, int open, int close, String str) {
        
        if(close == 0){
            ans.add(str);
            return ;
        }
        if(open > 0){
            generateString(ans, open-1, close, str + "(");
        }
        if(close > open){
            generateString(ans, open, close - 1, str + ")");
        }

    }

    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        generateString(ans, n-1, n, "(");
        return ans;
    }
}