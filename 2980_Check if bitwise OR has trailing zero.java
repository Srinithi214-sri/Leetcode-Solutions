class Solution {
    public boolean hasTrailingZeros(int[] nums) {
        boolean f=false;
        int c=0;
        for(int x:nums){
            if(x%2==0){
                c++;
                if(c==2){
                    f=true;
                    return f;
                }
            }
        }
        return f;
    }
}
