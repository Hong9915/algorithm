/*

*/
import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        Deque<Integer> bridge = new ArrayDeque<>();
        
        for (int i = 0 ; i < bridge_length; i++){
            bridge.offer(0);
        }
        
        int time = 0;
        int sum = 0;
        int idx = 0;
        
        while (idx < truck_weights.length){
            time ++;
            
            sum-=bridge.poll();
            
            if (weight >= sum + truck_weights[idx]){ // 
                bridge.offer(truck_weights[idx]);
                sum += truck_weights[idx];
                idx ++;
                
            } else{
                bridge.offer(0);
            }
        }
        
        return time + bridge.size();
    }
}