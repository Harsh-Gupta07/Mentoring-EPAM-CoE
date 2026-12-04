class Solution {
    public int[] nextGreaterElements(int[] nums) {
      int n = nums.length ;
      int ans[] = new int[n];
      Arrays.fill(ans , -1);

      for( int i = 0 ; i < n ; i++){
         for( int j = 1 ; j < n ; j++){
            int nextIdx = (i + j) % n ;

            if( nums[nextIdx] > nums[i]){
                ans[i] = nums[nextIdx];
                break ;
            }
         }
     
     }  
     return ans ;      
    }
}
