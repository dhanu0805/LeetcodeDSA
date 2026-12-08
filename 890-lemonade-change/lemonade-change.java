class Solution {
    public boolean lemonadeChange(int[] bills) {
        int a=0,b=0;
        for(int n:bills){
           if(n==5)a++;
           else if(n==10){
            if(a>=1){
                a--;
                b++;
            }else return false;
           } else{
            if(a>=1 && b>=1) {
                a--;
                b--;
            }else if(a>=3) a-=3;
            else return false;
           }
        }
        return true;
    }
}