import java.util.*;

class Solution {
    public int solution(int[][] maps) {
        int n = maps[0].length;
        int m = maps.length;
        
        int[] dx = {1,-1,0,0};
        int[] dy = {0,0,1,-1};
        
        int[][] dist = new int[m][n];
        Deque<int[]> q = new ArrayDeque<>();
        
        q.offer(new int[]{0,0});
        dist[0][0] = 1;
        
        while(!q.isEmpty()){
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            
            for (int i = 0 ; i < 4; i++){
                int nx = x + dx[i];
                int ny = y + dy[i];
                
                if (nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
                if (maps[ny][nx] == 0) continue;
                if (dist[ny][nx] != 0) continue;
                
                dist[ny][nx] = dist[y][x] + 1;
                q.offer(new int[]{nx,ny});
            }
        }
        
        
        return dist[m - 1][n - 1] == 0 ? -1 : dist[m - 1][n- 1];
    }
}