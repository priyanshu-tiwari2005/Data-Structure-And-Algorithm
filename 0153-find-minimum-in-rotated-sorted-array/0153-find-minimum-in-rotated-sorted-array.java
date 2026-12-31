class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int ans = -1;
        int start = 0;
        int end = n-1;

        while(start <= end){
            int mid = start + (end - start)/2;
            if(nums[mid] > nums[n-1]){
                start = mid+1;
            }else{
                ans = nums[mid];
                end = mid - 1;
            }
        }
        return ans;
    }
}