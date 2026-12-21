import java.util.*;

class Solution {
    public int solution(int[] people, int limit) {
        int answer = 0;
        
        Arrays.sort(people);
        int low = 0, high = people.length-1;
        while (low <= high) {
            if (low == high) {
                answer++;
                break;
            }
            if (people[low] + people[high] <= limit) {
                low++;
                high--;
                answer++;
            } else {
                high--;
                answer++;
            }
        }
        
        return answer;
    }
}