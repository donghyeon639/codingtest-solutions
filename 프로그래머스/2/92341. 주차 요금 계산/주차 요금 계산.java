import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        Map<String, Integer> parkedAt = new HashMap<>();
        Map<String, Integer> totalMinute = new HashMap<>();
        
        for(String record : records){
            String[] parts = record.split(" ");
            String[] time = parts[0].split(":");
            int minute = Integer.parseInt(time[0]) * 60 
                + Integer.parseInt(time[1]);
            String car = parts[1];
            if(parts[2].equals("IN")){
                parkedAt.put(car, minute);
            }
            else{
                int start = parkedAt.remove(car);
                int duration = minute - start;
                totalMinute.put(car, totalMinute.getOrDefault(car,0)+ duration);
            }
        }
        int lastTime = 23 * 60 + 59;
        for(String car : parkedAt.keySet()){
            int start = parkedAt.get(car);
            int duration = lastTime - start;
            totalMinute.put(car, totalMinute.getOrDefault(car,0) + duration);
        }
        String[] cars = totalMinute.keySet().toArray(new String[0]);
        Arrays.sort(cars);
        int len = totalMinute.size();
        int[] answer = new int[len];
        for(int i=0; i<len; i++){
            if(totalMinute.get(cars[i]) <= fees[0])
                answer[i] = fees[1];
            else{
                int totalmin = totalMinute.get(cars[i]) - fees[0];
                int fee =  (int)Math.ceil((double)totalmin/fees[2]);
                answer[i] = fees[1] + fee * fees[3];
             }
        }
        return answer;
    }
}