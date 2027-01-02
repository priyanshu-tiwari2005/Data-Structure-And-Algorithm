class Solution {
    public int largest(int nums[]){
        int max = Integer.MIN_VALUE;
        for(int i=0 ; i<nums.length ; i++){
            max = Math.max(max , nums[i]);
        }
        return max;
    }
    public int secondHighest(String s) {
        int n = s.length();
        HashSet<Integer>set = new HashSet<>();
        for(int i=0 ; i<n ; i++){
            char ch = s.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                set.add(ch-'0');
            }
        }

        int arr[] = new int[set.size()];
        int i=0;
        for(int num : set){
            arr[i++] = num ;
        }

        int firstLargest = largest(arr);
        for(int j=0 ; j<arr.length ; j++){
            if(arr[j] == firstLargest){
                arr[j] = Integer.MIN_VALUE ;
            }
        } 
        
        int secondLargest = largest(arr);
        if(secondLargest >= 0 ){
            return secondLargest;
        }

        return -1;
        
    }
}