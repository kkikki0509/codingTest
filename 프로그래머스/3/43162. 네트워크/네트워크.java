class Solution {
    boolean[] invited;
    public int solution(int n, int[][] computers) {
        invited = new boolean[n];
        int ans = 0;
        
        for(int node = 0; node < n; node++){
            if(!invited[node]){
                invited[node] = true;
                DFS(node, computers);
                ans++;
            }    
        }
        return ans;
    }
    
    public void DFS(int node, int[][] computers){
        
        for(int next = 0; next < computers[node].length; next++){
            if(computers[node][next] == 1 && !invited[next]){
                invited[next] = true;
                
                DFS(next, computers);
            }
        }
    }
}