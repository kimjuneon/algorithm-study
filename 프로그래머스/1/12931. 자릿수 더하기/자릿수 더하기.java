import java.util.*;

public class Solution {
    public int solution(int n) {
        int answer = 0;
        
        long div = 10;
        while (div/10 <= n) {
            answer += (n%div)/(div/10);
            div *= 10;
        }

        return answer;
    }
}