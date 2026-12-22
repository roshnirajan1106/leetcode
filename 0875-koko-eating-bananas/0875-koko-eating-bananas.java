class Solution {
    public boolean canKokoEat(long mid, int h, int[] piles){
        long ans =0;
        for(int i = 0; i<piles.length;i++){
            ans += piles[i] / mid;
            if( piles[i] % mid > 0 ) ans += 1;
        }
        return ans <= h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long sum = 0;

        for(int i  = 0;i<piles.length;i++){
            sum += piles[i];
        }
        long s = 1;
        long e = sum;
        long ans = s;
        while(s<=e){
            long mid = s + (e-s)/2;
            if(canKokoEat(mid, h, piles)){
                ans = mid;
                e = mid - 1;
            }else{
                s = mid + 1;
            }
        }
        return (int)ans;
    }
}