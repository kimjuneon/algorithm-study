import java.util.*;

class Solution {
    public long[] solution(int x, int n) {
        LinkedList<Long> list = new LinkedList<>();
        
        for (int i = 1; i <= n; i++)
            list.add((long)x*i);
        long[] answer = new long[list.size()];
        for (int i = 0; i < n; i++)
            answer[i] = list.poll();
        
        return answer;
    }
}