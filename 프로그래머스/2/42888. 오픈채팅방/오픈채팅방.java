import java.util.*;
class Solution {
    public String[] solution(String[] record) {
        Map<String, String> users = new HashMap<>();
        
        for(String rec : record){
            String[] parts = rec.split(" ");
            String userId = parts[1];
            if(parts[0].equals("Enter") || parts[0].equals("Change")){
                users.put(userId, parts[2]);
            }
        }
        List<String> message = new ArrayList<>();
        for(String rec : record){
            String[] parts = rec.split(" ");
            String userId = parts[1];
            String nickname = users.get(userId);
            if(parts[0].equals("Enter")){
                message.add(nickname + "님이 들어왔습니다.");
            }
            if(parts[0].equals("Leave")){
                message.add(nickname + "님이 나갔습니다.");
            }
        }
        return message.toArray(new String[0]);
    }
}