class Solution {
    public int[] solution(long n) {
        
        String str = Long.toString(n);
        int size = str.length();
        
        int[] answer = new int[size];
        for (int i = 0; i< size; i++) 
            answer[i] = str.charAt(size-1-i)-'0';
        
        return answer;
    }
}