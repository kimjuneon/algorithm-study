import java.util.*;

public class Solution {
    public int solution(int n) {
        int answer = 0;
        
        // n = 100000000;
        long div = 10;
        while (div/10 <= n) {
            System.out.println((n%div)/(div/10));
            answer += (n%div)/(div/10);
            div *= 10;
        }

        return answer;
    }
}