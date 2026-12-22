import java.util.*;

class Solution
{
    public int solution(String s)
    {
        Deque<Character> deque = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (deque.size() > 0 && deque.peekLast() == c) {
                deque.pollLast();
            } else
                deque.addLast(c);
        }

        return deque.size() == 0 ? 1 : 0;
    }
}