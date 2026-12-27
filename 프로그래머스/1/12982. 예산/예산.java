import java.util.*;

class Solution {
    public int solution(int[] d, int budget) {
        int answer = 0;
        
        Arrays.sort(d);
        int idx = 0;
        // System.out.println(Arrays.toString(d) + ", budget = " + budget);
        while (budget >= 0) {
            if (idx == d.length) {
                answer++;
                break;
            }
            budget -= d[idx];
            d[idx++] = -1;
            answer++;
            // System.out.println(Arrays.toString(d) + ", budget = " + budget);
        }
        
        return --answer;
    }
}