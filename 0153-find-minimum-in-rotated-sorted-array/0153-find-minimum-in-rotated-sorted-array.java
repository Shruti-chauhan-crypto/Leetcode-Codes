class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length-1;

        if(nums[l]<nums[r]) return nums[l];
        int mini = Integer.MAX_VALUE;

        while(l<=r){
            int mid = l + (r-l)/2;

            if(nums[mid]>=nums[l]){
                mini = Math.min(nums[l], mini);
                l = mid+1;
            } else if(nums[mid]<=nums[r]){
                mini = Math.min(nums[mid], mini);
                r = mid-1;
            }
        }

        return mini;
    }
}