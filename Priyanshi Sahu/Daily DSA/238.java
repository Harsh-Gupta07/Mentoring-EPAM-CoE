class Solution {
    public int[] productExceptSelf(int[] nums) {
        // calculate prefix 
        int n = nums.length ;
        int p = 1 ;
        int prefix[] = new int[n];

        for( int i =  0 ; i < n ; i++){
            prefix[i] = p ;
            p = p * nums[i];
        }

        //suffix
        int s = 1;
        int suffix[] = new int[n];

        for( int i = n - 1 ; i >= 0 ; i--){
            suffix[i] = s ;
            s = s * nums[i];
        }

        int ans[] = new int[n];
        for( int i = 0 ; i < n ; i++){
            ans[i] = prefix[i] * suffix[i];
        }
        return ans ;
    }
}
