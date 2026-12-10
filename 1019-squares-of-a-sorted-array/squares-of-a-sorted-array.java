
import java.util.Arrays;
class Solution {
    public int[] sortedSquares(int[] nums) {
        int n[]=new int[nums.length];
        
        for(int i=0;i<nums.length;i++){
            int a=nums[i]*nums[i];
            n[i]=a;
        }Arrays.sort(n);
        return n;

    }
}