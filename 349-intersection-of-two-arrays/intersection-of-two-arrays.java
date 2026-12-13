class Solution {
    public int[] intersection(int[] num1, int[] num2) {
       int a[]=new int[num1.length]; 
       int k=0;
       for(int i=0;i<num1.length;i++){
        for(int j=0;j<num2.length;j++){
            
            if(num1[i]==num2[j]){
                a[k]=num1[i];
               k++;
                break;
            }
        }
       }
       ArrayList<Integer>l=new ArrayList<>();
       for(int i=0;i<k;i++){
        if(!l.contains(a[i])){
            l.add(a[i]);
        }
       }
        int result[] = new int[l.size()];

        for (int i = 0; i < l.size(); i++) {
            result[i] = l.get(i);
        }
       return result;
    }
}