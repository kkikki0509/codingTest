import java.util.*;

class Solution {
    boolean[] invited;
    int[][] cpDungeons;
    int max = 0;
    
    public int solution(int k, int[][] dungeons) {
        invited = new boolean[dungeons.length];
        cpDungeons = dungeons;
        
        DFS(k, 0, -1);
        return max;
    }
    
    public void DFS(int hp, int level, int kind){    
        if(level > 8){
            return;
        }
        
        if(kind != -1 && hp < cpDungeons[kind][0]){
            return;
        }
        
        max = Math.max(max, level);
        
        for(int i = 0; i < cpDungeons.length; i++){
            if(invited[i]){
                continue;
            }
            
            invited[i] = true;
            if(kind == -1){
                DFS(hp, level + 1, i);
            }
            else{
                DFS(hp - cpDungeons[kind][1], level + 1, i);
            }
            invited[i] = false;
        }
    }
}