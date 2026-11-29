class Solution {
    public int lengthOfLastWord(String s) {
        String []arr=s.split(" ");
        int a=arr.length;
        int b=a-1;
        int c=0;
        for(int i=0;i<arr[b].length();i++){
            c++;
            

        }
        return c;
    }
}