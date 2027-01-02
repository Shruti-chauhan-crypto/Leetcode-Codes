class Solution {
    public int maxDistance(int[] position, int m) {

        int n = position.length;
        Arrays.sort(position);
        int start = 1;
        int end = position[n-1] - position[0];

        while(start <= end){
            int mid = start + (end-start)/2;

            if(canPlaced(position, m, mid)){
                start = mid+1;
            } else {
                end = mid-1;
            }
        }

        return end;
    }

    public boolean canPlaced(int[] position, int m, int mid){
        int placed = 1;
        int last = position[0];

        for(int i=1; i<position.length; i++){
            if(position[i]-last >= mid){
                placed++;
                last = position[i];
            }
        }

        return placed>=m;
    }
}