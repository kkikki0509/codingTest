import java.util.*;
class Solution {
    public int[] solution(int n) {
        int[][] arr = new int[n][n];
        int val = 1;
        int row = 0;
        int col = 0;
        
        while(true){
            boolean flag1 = false;
            boolean flag2 = false;
            boolean flag3 = false;
            
            while(row < n && arr[row][col] == 0){
                arr[row++][col] = val++;
                flag1 = true;
            }
            
            row -= 1; // 보정
            col += 1;
            
            while(col < n && arr[row][col] == 0){
                arr[row][col++] = val++;
                flag2 = true;
            }
            
            col -= 2; // 보정
            row -= 1;
            
            while(col >= 0 && row >= 0 && arr[row][col] == 0){
                arr[row--][col--] = val++;
                flag3 = true;
            }
            
            col += 1;
            row += 2;
            
            if(!flag1 && !flag2 && !flag3){
                break;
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