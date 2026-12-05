/*
prices 생각하지말고 일단 stack에 idx를 넣음
stack모든 스택을 조회하면서 떨어진게있으면 out 시키면서 idx자리에 값을 넣어줌
*/
import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = prices.length;
        int[] answer = new int[n];
        
        for (int i = 0 ; i < n; i++){
            while(!stack.isEmpty() && prices[stack.peek()] > prices[i]){
                int idx = stack.pop();
                answer[idx] = i - idx;
            }
            stack.push(i);
        }
        while(!stack.isEmpty()){
            int idx = stack.pop();
            answer[idx] = n - idx -1;
        }
        return answer;
    }
}