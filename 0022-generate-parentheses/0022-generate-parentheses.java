class Solution {
    public void generateString(List<String> ans, int open, int close, StringBuilder str) {

        if (close == 0) {
            ans.add(str.toString());
            return;
        }
        if (open > 0) {
            str.append('(');
            generateString(ans, open - 1, close, str);
            str.deleteCharAt(str.length() - 1);
        }
        if (close > open) {
            str.append(')');
            generateString(ans, open, close - 1, str);
            str.deleteCharAt(str.length() - 1);
        }

    }

    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        generateString(ans, n - 1, n, sb);
        return ans;
    }
}