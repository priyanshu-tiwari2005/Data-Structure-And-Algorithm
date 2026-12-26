class Solution {
    public void rotate(int[][] nums) {
        int n = nums.length;
        // transpose matrix

        for(int i=0 ; i<n ; i++){
            for(int j=i+1; j<n ; j++){
                 int temp = nums[i][j];
                 nums[i][j] = nums[j][i];
                 nums[j][i] = temp;
            }
        }

        // reverse each row

        for(int i=0 ; i<n ; i++){
            int start = 0;
            int end = n-1;

            while(start < end){
                int temp = nums[i][start];
                nums[i][start] = nums[i][end];
                nums[i][end] = temp;
                start++;
                end--;
            }

        }
    }
}