class Solution {
    public int addDigits(int n) {
        if(n<10){
            return n;
        }
        while(n>=10){
            int s=0;
            while(n>0){
            int a=n%10;
            s+=a;
            n=n/10;
        }
        n=s;
    }
    return n;
}
}