// LC : 875. Koko Eating Bananas
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = getMax(piles);
        while(low < high){
            int mid = low + (high - low) / 2;
            long hrs = totalhours(piles, mid);
            if(hrs <= h){
                high = mid;
            }
            else {
                low = mid + 1;
            }
        }
        return low;
    }

    private long totalhours(int[] piles, int hour){
        long totalHrs = 0;
        for(int p : piles){
            totalHrs += (p + hour - 1) / hour;
        }
        return totalHrs;
    }

    private int getMax(int[] piles){
        int max = piles[0];
        for(int p : piles){
            max = Math.max(max, p);
        }
        return max;
    }
}
