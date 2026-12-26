class Solution {
    public int maxArea(int[] height) {
        int n = height.length; 
        int start = 0;
        int end = n - 1;
        int maxWater = Integer.MIN_VALUE;

        while(start < end){
            int ht = Math.min(height[start] , height[end]);
            int bt = end - start;
            int currWater = ht * bt;
            maxWater  =  Math.max(currWater , maxWater);
            if(height[start] < height[end]){
                start++;
            }else{
                end--;
            }
        }
        return maxWater;

    }
}