class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
      Stack<Integer> s = new Stack<>();
      HashMap<Integer , Integer> map = new HashMap<>();

      for( int num : nums2){
        while( !s.isEmpty() && num > s.peek()){
            int smaller = s.pop();
            map.put( smaller , num );
        }
        s.push(num);
      } 
      //remaing ele who has no greater ele 
      while( !s.isEmpty()){
        map.put(s.peek() , -1);
        s.pop();
      }
      int arr[] = new int[nums1.length];
      for( int i = 0 ; i < arr.length ; i++){
        arr[i] = map.get(nums1[i]);
      }
      return arr ;
    }
}
