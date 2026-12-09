class Solution {
    public String removeKdigits(String num, int k) {
     Stack<Character> s = new Stack<>() ;

     for( int i = 0 ; i < num.length() ; i++ ){
        char ch = num.charAt(i);

        while( !s.isEmpty() && k > 0 && s.peek() > ch){
            s.pop();
            k-- ;
        }
        s.push(ch);
     }

     while( k > 0) {
        s.pop();
        k--;
     }  

     StringBuilder ans = new StringBuilder();
     while( !s.isEmpty()){
        ans.append( s.pop());
     }
     ans.reverse();

     int i = 0 ;
     while( i < ans.length() && ans.charAt(i) == '0'){
        i++;
     } 

     String result = ans.substring(i);

     if( result.isEmpty() ){
        return "0";
     }else{
        return result ;
     }
    }
}
