class Solution {
    public boolean canKokoEat(long mid, int h, int[] piles){
        long ans =0;
        for(int p : piles){
            ans += (p-1 )/ mid + 1;
        }
        return ans <= h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long e = 0;
        for(int i  = 0;i<piles.length;i++){
            e = Math.max(e, piles[i]);
        }
        long s = 1;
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