import java.util.*;

class Solution {
    public int solution(int[][] maps) {
        Deque<int[]> deq = new ArrayDeque<>();
        int[] x = {0, 0, 1, -1};
        int[] y = {1, -1, 0, 0};
        int n = maps.length;
        int m = maps[0].length;
        boolean[][] invited = new boolean[n][m];
        int ans = 0;
        
        invited[0][0] = true;
        deq.offerLast(new int[]{0, 0, 1});
        
        while(!deq.isEmpty()){
            int[] xy = deq.pollFirst();
            int xP = xy[0];
            int yP = xy[1];
            int dist = xy[2];
            
            if(xP == n - 1 && yP == m - 1){
                ans = dist;
                break;
            }
            
            for(int i = 0; i < 4; i++){
                int newX = xP + x[i];
                int newY = yP + y[i];
                
                if(newX >= 0 && newY >= 0 && newX < n && newY < m && maps[newX][newY] == 1 
                   && !invited[newX][newY]) {
                    invited[newX][newY] = true;
                    deq.offerLast(new int[]{newX, newY, dist + 1});
                }
            }
        }
        
        if(ans == 0){
            ans = -1;
        }
        
        return ans;
    }
}