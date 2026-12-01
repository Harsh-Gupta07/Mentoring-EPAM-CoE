class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        int n=arr.length;
        ArrayList<Integer>ans=new ArrayList<>();
        Stack<Integer>st=new Stack<>();
        int arr2[]=new int[n];
        for(int i=n-1;i>=0;i--){
        while(st.size()>0 && st.peek()<=arr[i]){
            st.pop();
        }
      arr2[i]=st.isEmpty() ?-1:st.peek();
        st.push(arr[i]);
    }
    for(int i=0;i<n;i++){
        ans.add(arr2[i]);
    }
    return ans;
    }
}
