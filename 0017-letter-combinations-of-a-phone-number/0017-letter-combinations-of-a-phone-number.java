class Solution {
    String arr[] = new String[] { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };

    public void buildCombination(String digits, List<String> ans, int i, StringBuilder sb) {
        if (i == digits.length()) {
            ans.add(sb.toString());
            return;
        }
        int digit = digits.charAt(i) - '0';
        for (char ch : arr[digit].toCharArray()) {
            sb.append(ch);
            buildCombination(digits, ans, i + 1, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();

        buildCombination(digits, ans, 0, new StringBuilder());
        return ans;
    }
}