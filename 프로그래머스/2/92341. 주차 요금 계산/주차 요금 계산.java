import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        Map<String, Integer> hash = new TreeMap<>();
        Map<String, Integer> sumTime = new TreeMap<>();
        
        for(String list : records){
            String[] info = list.split(" ");
            
            String[] t = info[0].split(":");
            int time = Integer.parseInt(t[0]) * 60 + Integer.parseInt(t[1]);
            
            String carNum = info[1];
            String state = info[2];
            
            if(state.equals("IN")){
                hash.put(carNum, time);
            }
            else{
                int enterTime = hash.remove(carNum);
                int use = time - enterTime;
                sumTime.put(carNum, sumTime.getOrDefault(carNum, 0) + use);
            }
        }
        
        for(Map.Entry<String, Integer> entry : hash.entrySet()){
            int time = 23 * 60 + 59;
            int use = time - entry.getValue();
            String carNum = entry.getKey();
            sumTime.put(carNum, sumTime.getOrDefault(carNum, 0) + use);
        }
        
        int[] ans = new int[sumTime.size()];
        int idx = 0;
        for(int val : sumTime.values()){
            if(val <= fees[0]){
                ans[idx++] = fees[1];
            }
            else{
                int sub = val - fees[0];
                int cal = 0;
                
                if(sub % fees[2] == 0){
                    cal = sub / fees[2];
                }
                else{
                    cal = sub / fees[2] + 1;
                }
                
                ans[idx++] = fees[1] + cal * fees[3];
            }
        }
        
        return ans;
    }
}