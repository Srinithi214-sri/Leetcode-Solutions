class Solution {
    public int[] sortByBits(int[] arr) {
        Arrays.sort(arr);
        int h=0;
        int[] f=new int[arr.length];
       for(int i=0;i<32;i++){
        for(int x:arr){
            if(Integer.bitCount(x)==i){
                f[h]=x;
                h++;
            }
        }
       }
       return f;
    }
}
