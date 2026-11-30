class Solution {
    public String reverseWords(String s) {
        String[]a=s.split(" ");
        String r="";
        for(int i=0;i<a.length;i++){
            for(int j=a[i].length()-1;j>=0;j--){
r+=a[i].charAt(j);
            }
            if(i!=a.length-1){

            r=r+" ";
            }
        }
        return r;
    }
}