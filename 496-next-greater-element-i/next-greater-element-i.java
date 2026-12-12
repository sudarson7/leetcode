class Solution {
    public int[] nextGreaterElement(int[] num1, int[] num2) {
        int []n=new int[num1.length];
        for(int i=0;i<num1.length;i++){
            int a=-1;
            n[i]=-1;
            for(int j=0;j<num2.length;j++){
if(num1[i]==num2[j]){
a=j;
break;
}
            }
            for(int j=a+1;j<num2.length;j++){
if(num2[j]>num1[i]){
    n[i]=num2[j];
    break;
}
            }
        }
        return n;
    }
}