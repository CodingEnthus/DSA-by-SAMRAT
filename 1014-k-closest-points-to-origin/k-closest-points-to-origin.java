public class Pair implements Comparable<Pair>{
    int[] point;
    int distance;
    Pair(int[] point,int distance){
        this.distance=distance;
        this.point=point;
    }
    
    public int compareTo(Pair other){
        return Integer.compare(other.distance,this.distance);
    }
}
class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] ans=new int[k][2];
        PriorityQueue<Pair> pq=new PriorityQueue<>();
        for(int[] point:points){
            int distance=point[0]*point[0]+point[1]*point[1];
            Pair p=new Pair(point,distance);
            pq.offer(p);
            if(pq.size()>k){
                pq.poll();
            }
        }
        while(pq.size()!=0){
            for(int i=0;i<k;i++){
                    Pair p=pq.poll();
                    ans[i]=p.point;
            }
        }
        return ans;

        
        
    }
}