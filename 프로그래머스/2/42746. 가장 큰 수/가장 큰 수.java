import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        String[] s = new String[numbers.length];
        
        for(int i = 0; i < numbers.length; i++){
            s[i] = String.valueOf(numbers[i]);
        }
        
        Arrays.sort(s, (a, b) -> (a + b).compareTo(b + a));
        
        String ans = "";
        int maxLen = numbers.length - 1;
        for(int i = maxLen; i >= 0; i--){
            if(s[maxLen].equals("0")){
                return "0";
            }
            ans += s[i];
        }
    
        return ans;
    }
}