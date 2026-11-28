class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int s=0;
        int b=x;
        int c=0;

    while(b>0){
        int a=b%10;
         s=s*10+a;
         b=b/10;

    }
    if(s==x){
        c=1;
        
    }
    if(c==1){
        return true;
    }
    else{
        return false;
    }
    }
}