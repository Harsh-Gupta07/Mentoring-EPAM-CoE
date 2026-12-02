class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int k=nums[0];
        for(int i=0;i<=n-1;i++){
            if(i>k){
                return false;
            }
            
            
         if(i+nums[i]>k){
             k=i+nums[i];
         }   
        }
        return true;
    }
}
