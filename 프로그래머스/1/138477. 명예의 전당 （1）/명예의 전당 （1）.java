import java.util.*;

class Solution {
    public int[] solution(int k, int[] score) {
        int[] answer = new int[score.length];
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < k; i++) {
            if (i >= score.length)
                break;
            queue.add(score[i]);
            if (min > score[i])
                min = score[i];
            answer[i] = min;
        }
        
        for (int i = k; i < score.length; i++) {
            // System.out.print(queue);
            min = queue.poll();
            // System.out.println(", min = " + min);
            if (min > score[i]) {
                answer[i] = min;
                queue.add(min);
            } else {
                queue.add(score[i]);
                answer[i] = queue.peek();
            }
        }
        
        return answer;
    }
}