class Solution {
    long Totalhours(int[] piles,int val){
        long total=0;
        for(int ban:piles){
            total+=(ban+val-1)/val;
        }
        return total;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int maxpile=Arrays.stream(piles).max().getAsInt();
        int low=1;
        int high=maxpile;
        int ans=maxpile;
        while(low<=high){
            int mid=(low+high)/2;
            long hour=Totalhours(piles,mid);

            if(hour<=h){
                ans=mid;
                high=mid-1;
            }else {
                low=mid+1;
            }
            
        }
        return ans;
    }

}
