class Solution {
    public int fib(int n) {
        int c=0;
      if(n==0||n==1){
        return n;
      }
      else{
        return fib(n-1)+fib(n-2);
      }
    }
    }