class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int s=0;
        int b=x;
        while(b>0){
            int a=b%10;
s=s*10+a;
b=b/10;
        }
        if(x==s){
            return true;
        }
        return false;
    }
}