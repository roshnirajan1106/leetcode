class Solution {
    public int characterReplacement(String s, int k) {
        int[] charArray = new int[27];
        int left = 0;
        int right = 0;
        int maxFreq = 0;
        int ans = 0;
        while (right < s.length()) {
            charArray[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, charArray[s.charAt(right) - 'A']);
            if (right - left + 1 - maxFreq > k) {
                charArray[s.charAt(left) - 'A']--;
                left++;
            }
            ans = Math.max(ans, right - left + 1);
            right++;
        }
        return ans;
    }
}