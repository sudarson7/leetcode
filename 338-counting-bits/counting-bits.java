class Solution {
    public int[] countBits(int n) {
        int[]aa=new int[n+1];
       for(int i=0;i<=n;i++){
         int c=0;
       int  nn=i;
        while(nn>0){
            c=(nn%2)+c;
            nn/=2;
        }
     
        
        aa[i]=c;
       } 
       return aa;
    }
}