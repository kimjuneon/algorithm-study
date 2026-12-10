import java.util.*;

class Solution {
    public int solution(int[] elements) {
        Set<Integer> set = new HashSet<>();
        // 연속하는 원소의 갯수
        for (int i = 1; i <= elements.length; i++) {
            // 시작 원소
            for (int j = 0; j < elements.length; j++) {
                // 시작 원소로부터 연속하는 원소의 갯수만큼 더하기
                int tmp = 0;
                for (int k = 0; k < i; k++) {
                    tmp += elements[(j + k) % elements.length];
                }
                set.add(tmp);
            }
        }
        
        return set.size();
    }
}