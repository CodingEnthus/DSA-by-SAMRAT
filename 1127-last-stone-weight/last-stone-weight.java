class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        if(stones.length==1){
            return stones[0];
        }
        for(int stone:stones){
            pq.offer(stone);
        }
        while(pq.size()>1){
            int y=pq.poll();
            int x=pq.poll();
            if(x!=y){
                y=y-x;
                pq.offer(y);
            }
        }
        return pq.size()==0? 0:pq.peek();
    }
}