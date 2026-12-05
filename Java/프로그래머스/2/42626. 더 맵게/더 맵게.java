import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        for (int s : scoville){
            pq.offer(s);
        }
        
        int count = 0;
        
        while (pq.peek() < K){ // 가장 작은게 아래로가도록
            if (pq.size() < 2){
                return -1;
            }
            
            int first = pq.poll();
            int second = pq.poll();
            
            pq.offer(first+second*2);
            count++;
        }
        
        return count;
    }
}