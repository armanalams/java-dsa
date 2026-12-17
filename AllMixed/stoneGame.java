class Solution {
    public int lastStoneWeight(int[] stones) {
        int n=stones.length;
        if(n==1){
            return stones[0];
        }

        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
       for  (int stone:stones){
        pq.offer(stone);

       }
       while(pq.size()>1){
        int stoney=pq.poll();
        int stonex=pq.poll();
        pq.offer(stoney-stonex);
       }

       if(pq.isEmpty())return 0;

       return pq.poll();
    }
}
