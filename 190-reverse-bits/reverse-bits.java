class Solution {
    public int reverseBits(int n) {
     String a=Integer.toBinaryString(n);
     String xx="";
     while(a.length()<32){
        a='0'+a;
     }
     for(int i=a.length()-1;i>=0;i--){
    xx+=a.charAt(i);
     } 
     int v=Integer.parseInt(xx,2);
     return v;
    }
}