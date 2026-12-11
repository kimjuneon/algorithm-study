import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        
        List<Integer> list = new LinkedList<>();
        int idx = 0;
        while(idx < progresses.length) {
            for (int i = 0; i < progresses.length; i++) {
                progresses[i] += speeds[i];
            }
            if (progresses[idx] >= 100) {
                int count = 0;
                while (progresses[idx] >= 100) {
                    idx++;
                    count++;
                    if (idx == progresses.length)
                        break;
                }
                list.add(count);
            }
        }
        
        int size = list.size();
        int[] answer = new int[size];
        for (int i = 0; i < size; i++) {
            answer[i] = list.get(i);
        }
        
        return answer;
    }
}