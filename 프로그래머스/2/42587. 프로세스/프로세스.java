import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 1;
        
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i : priorities)
            deque.addLast(i);
        int size = deque.size();
        while (size > 0) {
            int max = 0;
            size = deque.size();
            // 최대 우선순위 확인
            for (int i = 0; i < size; i++) {
                int tmp = deque.pollFirst();
                if (max < tmp)
                    max = tmp;
                deque.addLast(tmp);
            }
            // 최대 우선순위 poll
            for (int i = 0; i < size; i++) {
                int tmp = deque.pollFirst();
                if (max == tmp) {
                    if (location == 0)
                        return answer;
                    location--;
                    break;
                }
                deque.addLast(tmp);
                location = (location > 0) ? location-1 : size-1;
                // System.out.println(deque + ", location = " + location);
            }
            answer++;
            // System.out.println(deque + ", location = " + location + ", answer = " + answer);
        }
        
        return answer;
    }
}