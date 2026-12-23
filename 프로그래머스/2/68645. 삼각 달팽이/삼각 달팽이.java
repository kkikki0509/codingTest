class Solution {
    public int[] solution(int n) {
        int[][] arr = new int[n][n];
        int row = -1;
        int col = 0;
        int val = 1;
        
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                if(i % 3 == 0){
                    row++;
                }
                else if(i % 3 == 1){
                    col++;
                }
                else{
                    row--;
                    col--;
                }
                
                arr[row][col] = val++;
            }
        }
        
        int[] ans = new int[n * (n + 1) / 2];
        int k = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j <= i; j++){
                ans[k++] = arr[i][j];
            }
        }
        return ans;
    }
}