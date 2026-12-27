class Solution {
    public int numberOfSubstrings(String s) {
        int[] arr = new int[3];
        int start = 0, end = 0;
        int cnt = 0;
        while (end < s.length()) {
            int pos = s.charAt(end) - 'a';
            arr[pos]++;
            while (start <= end && arr[0] > 0 && arr[1] > 0 && arr[2] > 0) {
                cnt += s.length() - end;
                arr[s.charAt(start) - 'a']--;
                start++;
            }
            end++;
        }
        while (start < end && arr[0] > 0 && arr[1] > 0 && arr[2] > 0) {
            cnt ++;
            char ch = s.charAt(start);
            arr[ch-'a'] --;
            start ++;
        }
        return cnt;
    }
}