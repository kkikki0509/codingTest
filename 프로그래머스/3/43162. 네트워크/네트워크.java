import java.util.*;

class Solution {
    int[][] cpComputers;
    boolean[] invited;
    ArrayList<Integer>[] arr;
    int cnt = 0;
    
    public int solution(int n, int[][] computers) {
        arr = new ArrayList[n + 1]; // 1~n
        cpComputers = computers;
        invited = new boolean[n + 1]; // 1~n
        
        for(int i = 1; i <= n; i++){ // 1~n
            arr[i] = new ArrayList<>();
        }
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < computers[i].length; j++){
                
                if(i != j && computers[i][j] == 1){
                    arr[i + 1].add(j + 1); // 1~n
                }
            }
        }
        
        for(int i = 1; i <= n; i++){
            if(!invited[i]){
                DFS(i);
                cnt++;
            }
        }
        
        return cnt;
    }
    
    public void DFS(int node){
        
        invited[node] = true;
        
        for(int i = 0; i < arr[node].size(); i++){
            
            int nearNode = arr[node].get(i);
            
            if(!invited[nearNode]){    
                System.out.println("현재 방문할 노드 : " + nearNode);
                DFS(nearNode);
            }
        }
        
    }
}