class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int maxCap = 0;
        int minCap = 0;

        for(int w: weights){
            minCap = Math.max(minCap, w);
            maxCap += w;
        }

        while(minCap <= maxCap){
            int mid = minCap + (maxCap - minCap)/2;

            if(isValid(weights, days, mid)){
                maxCap = mid-1;
            } else {
                minCap = mid+1;
            }
        }

        return minCap;
    }

    public boolean isValid(int[] weights, int days, int mid){

        int day = 1;
        int cap = 0;

        for(int i=0; i<weights.length; i++){

            if(cap + weights[i] <= mid){
                cap += weights[i];
            } else {
                cap = weights[i];
                day++;
            }
        }

        return day <= days;
    }
}