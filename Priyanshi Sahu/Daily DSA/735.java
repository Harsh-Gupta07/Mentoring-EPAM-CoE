class Solution {
    public int[] asteroidCollision(int[] asteroids) {
       Stack<Integer> s = new Stack<>();

       for( int current : asteroids){
          boolean alive = true ;

        while( !s.isEmpty() && s.peek() > 0 && current < 0){
            if( Math.abs(s.peek()) < Math.abs(current)){
                s.pop();
            }
            else if( Math.abs(s.peek()) == Math.abs(current)){
                s.pop();
                alive = false ;
                break ;
            }
            else{
                alive = false ;
                break ;
            }
        }
        if( alive == true){
            s.push(current);
        }
       }
       int[] ans = new int[s.size()];
       for( int i = 0 ; i < ans.length ; i++){
        ans[i] = s.get(i);
       }
       return ans ; 
    }
}
