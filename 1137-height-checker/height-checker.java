import java.util.Arrays;
class Solution {
    public int heightChecker(int[] h) {
        int []e=new int[h.length];
        for(int i=0;i<h.length;i++){
            e[i]=h[i];
        }
            Arrays.sort(e);
int c=0;
        for(int i=0;i<h.length;i++){
            if(h[i]!=e[i]){
                c++;
            }
        }
        return c;
    }
}