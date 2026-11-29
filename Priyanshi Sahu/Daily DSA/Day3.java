//Lomgest Subarray with sum 0 
class Solution {
    public int maxLen(int[] arr) {
        // Your code goes here
        int[] prefix = new int[arr.length];
        int sum = 0 ;
        for( int i = 0 ; i < arr.length ; i++){
            sum += arr[i];
            prefix[i] = sum ;
        }
        int maxLen = 0 ;
        HashMap<Integer , Integer> map = new HashMap<>();
        for( int i = 0 ; i < prefix.length ; i++){
            if( prefix[i] == 0){
            maxLen = i + 1 ;
            }

            if( map.containsKey(prefix[i])){
                int length = i - map.get( prefix[i]);
                maxLen = Math.max( maxLen , length);
            }
            else{
                map.put( prefix[i] , i);
            }
        }
        return maxLen ;
    }
}
