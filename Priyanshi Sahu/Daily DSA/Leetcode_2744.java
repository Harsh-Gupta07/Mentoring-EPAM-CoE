class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int count = 0 ;
        for( int i = 0 ; i < words.length -1 ; i++){
            String check = words[i];
            for( int j = i+1 ; j < words.length ; j++){
                if( check.charAt(0) == words[j].charAt(1) && check.charAt(1) == words[j].charAt(0) ){
                    count++;
                }
            }
        }
        return count ;
    }
}
