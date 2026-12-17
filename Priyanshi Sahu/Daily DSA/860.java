class Solution {
    public boolean lemonadeChange(int[] bills) {
        List<Integer> cash = new ArrayList<>();

        for( int bill : bills){

            if(bill == 5){
                cash.add(5);
            }
            else if(bill == 10 ){
                if(cash.contains(5)){
                cash.remove(Integer.valueOf(5));
                cash.add(10);
            }else{
                return false ;
            }
            }
            else{
                if( cash.contains(10) && cash.contains(5)){
                    cash.remove(Integer.valueOf(10));
                    cash.remove(Integer.valueOf(5));
                    cash.add(20);
                }
                else{
                    //if three 5
                    int count = 0;
                    for(int i : cash){
                        if( i == 5 ){
                            count++;
                        }
                    }
                    if(count >= 3){
                        for( int j = 0 ; j < 3 ; j++ ){
                          cash.remove(Integer.valueOf(5));
                        }
                        cash.add(20);
                    } else{
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
