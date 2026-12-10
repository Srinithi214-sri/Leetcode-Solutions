class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        map.put(nums[i],i);
       }
       for(int[] op:operations){
        int e=op[0];
        int r=op[1];
        int ind=map.get(e);
        nums[ind]=r;
        map.put(r,ind);
       }
       return nums;
    }
}
