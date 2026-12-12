public class KokoEatingBananas{
    public int minEatingSpeed(int[] piles, int h){
        int left = 1;
        int right = getMaxPile(piles);
        
        while(left<right){
            int mid = left + (right-left) / 2;
            if(canEatAll(piles, mid, h)){
                right = mid;
            }
            else{
                left = mid+1;
            }
        }

        return left;
    }

    private int getMaxPile(int[] piles){
        int max = 0;
        for(int pile:piles){
            max = Math.max(max, pile);
        }
        return max;
    }

    private boolean canEatAll(int[] piles, int mid, int h){
        int actualHours = 0;
        for(int x:piles){
            actualHours += x/mid;
            if(x%mid != 0){
                actualHours++;
            }
        }
        return actualHours <= h;
    }
}