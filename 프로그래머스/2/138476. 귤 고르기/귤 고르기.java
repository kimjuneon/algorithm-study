import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        
        Arrays.sort(tangerine);
        int prev = tangerine[0];
        int[] count = new int[tangerine.length];
        int j = 0;
        count[j]++;
        for (int i = 1; i < tangerine.length; i++) {
            if (tangerine[i] != prev) {
                count[++j]++;
                prev = tangerine[i];
            }
            else
                count[j]++;
        }
        
        Arrays.sort(count);
        
        int p = count.length - 1;
        while(k > 0) {
            k -= count[p--];
            answer++;
        }
        
        return answer;
    }
}