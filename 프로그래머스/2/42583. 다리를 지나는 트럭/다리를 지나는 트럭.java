import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        int answer = 0;
        
        LinkedList<Integer> list = new LinkedList<>();
        LinkedList<Integer> timeList = new LinkedList<>();
        int sum = 0, idx = 0;
        while (idx < truck_weights.length || list.size() > 0) {
            if (list.size() > 0 && answer - timeList.peek() >= bridge_length) {
                sum -= list.poll();
                timeList.poll();
            }
            
            if (idx < truck_weights.length && list.size() < bridge_length && sum + truck_weights[idx] <= weight) {
                list.add(truck_weights[idx]);
                timeList.add(answer);
                sum += truck_weights[idx++];
            }
                
            answer++;
            // System.out.println(list + ", sum = " + sum);
        }
        
        return answer;
    }
}