class Solution {
    public int smallestAbsent(int[] nums) {
        ArrayList<Integer> l=new ArrayList<>();
        int sum=0;
        // if(nums.length==1&&nums[0]<0) return 1;
        for(int x:nums){
            l.add(x);
            sum+=x;
        }
        double avg=(double)sum/nums.length;
        int h=Math.max(1,(int)Math.floor(avg)+1);
        while(l.contains(h)){
            h++;
        }
        return h;

    }
}
