class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        for (int i = 0; i < cardPoints.length; i++) {
            sum += cardPoints[i];
            cardPoints[i] = sum;
        }
        if(k == cardPoints.length) return sum;
        int start = 0;
        int end = cardPoints.length - k;
        int ans = cardPoints[end-1];
        while (end < cardPoints.length ) {
            ans = Math.min(ans, cardPoints[end] - cardPoints[start]);
            start ++;
            end ++ ;
        }
        return sum-ans;
    }
}