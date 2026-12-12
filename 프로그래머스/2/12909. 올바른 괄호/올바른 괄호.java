import java.util.*;

class Solution {
    boolean solution(String s) {
        boolean answer = true;

        Deque<Character> deque = new ArrayDeque<>();
        deque.addFirst(s.charAt(0));
        
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == '(')
                deque.addFirst('(');
            else if (s.charAt(i) == ')') {
                if (deque.size() < 1)
                    return false;
                if (deque.pollFirst() != '(')
                    return false;
            }
        }
        
        if(deque.size() != 0)
            return false;

        return answer;
    }
}