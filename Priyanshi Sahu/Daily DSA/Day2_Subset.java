class Solution {
    public List<List<Integer>> subsets(int[] nums) {
     List<Integer> temp = new ArrayList<>();
     List<List<Integer>> ans = new ArrayList<>();
     helper( 0 , nums , temp , ans);
     return ans;   
    }
    public void helper( int idx , int[] nums , List<Integer> temp , List<List<Integer>> ans){
        if( idx == nums.length){
            ans.add(new ArrayList(temp));
            return;
        }
        //include
        temp.add(nums[idx]);
        helper( idx + 1 , nums , temp , ans );
        
        //exclude
        temp.remove( temp.size()-1);
        helper( idx + 1 , nums , temp , ans);

    }
}
