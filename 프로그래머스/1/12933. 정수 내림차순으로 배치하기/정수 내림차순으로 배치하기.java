import java.util.*;

class Solution {
    public long solution(long n) {
        long answer = 0;
        
        String str = Long.toString(n);
        char[] arr = new char[str.length()];
        for (int i = 0; i < arr.length; i++)
            arr[i] = str.charAt(i);
        Arrays.sort(arr);
        StringBuilder sb = new StringBuilder();
        for (int i = arr.length-1; i >= 0; i--) 
            sb.append(arr[i]);
        
        answer = Long.parseLong(sb.toString());
        
        return answer;
    }
}