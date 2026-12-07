class Solution {
    public int missingNumber(int[] nums) {
        int s=0;
        for(int i=0;i<=nums.length;i++){
           s=s+i; 
         
    }
    int ss=0;
    for(int i=0;i<nums.length;i++){
        ss=ss+nums[i];
    }
    int b=s-ss;
    return b;
}
}