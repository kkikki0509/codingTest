class Solution {
    int[] cpNumbers;
    int cpTarget;
    int cnt = 0;
    
    public int solution(int[] numbers, int target) {
        cpNumbers = numbers;
        cpTarget = target;
        
        DFS(0, 0, 0);
        
        return cnt;
    }
    
    public void DFS(int depth, int val, int idx){                                         
        if(depth == cpNumbers.length && val == cpTarget){
            cnt++;
        }
        
        if(depth >= cpNumbers.length){
            return;
        }
        
        DFS(depth + 1, val + cpNumbers[idx], idx + 1);
        DFS(depth + 1, val - cpNumbers[idx], idx + 1);
    }
}