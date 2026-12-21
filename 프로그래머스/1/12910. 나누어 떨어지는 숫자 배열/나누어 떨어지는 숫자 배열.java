import java.util.*;

class Solution {
    public int[] solution(int[] arr, int divisor) {
        LinkedList<Integer> list = new LinkedList<>();
        for (int a : arr) 
            if (a % divisor == 0)
                list.add(a);
        
        int[] answer = new int[list.size()];
        
        if (answer.length == 0)
            return new int[]{-1};
        
        for (int i = 0; i < list.size(); i++) 
            answer[i] = list.get(i);
        Arrays.sort(answer);
        return answer;
    }
}