class Solution {
    public int[] decompressRLElist(int[] nums) {
        ArrayList<Integer> l=new ArrayList<>();
        int i=0;
        while(i<=nums.length-2){
            // int h=nums[i];
            int h2=nums[i+1];
            while(nums[i]-->0){
                l.add(h2);           
            }
            i+=2;
        }
        int k=0;
        int[] num=new int[l.size()];
        for(int x:l){
            num[k]=x;
            k++;
        }
        return num;
    }
}
