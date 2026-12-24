class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer , Integer>freq = new HashMap<>();

        for(int i=0 ; i<n ; i++){
            if(!freq.containsKey(nums[i])){
                freq.put(nums[i] , 1);
            }else{
                freq.put(nums[i] , freq.get(nums[i])+1);
            }
        }

        for(int key : freq.keySet()){
            int val = freq.get(key);
            if(val > n/2){
                return key;
            }
        }
        return -1;
    }
}