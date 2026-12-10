class Solution {
    public int lastStoneWeight(int[] stones) {
       
        PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
        for(int x:stones){
            q.add(x);
        }
        while(q.size()>1){
            int x=q.peek();
            q.poll();
            int y=q.peek();
            q.poll();
            if(x!=y) q.add(x-y);
        }
        if(q.size()==0) return 0;
        return q.peek();
    }
}
