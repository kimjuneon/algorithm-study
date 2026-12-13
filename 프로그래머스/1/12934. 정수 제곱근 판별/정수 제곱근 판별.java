class Solution {
    public long solution(long n) {
        long answer = -1;
        
        for (long i = 0; i < 1000000000; i++) {
            if (i * i == n)
                return (i+1) * (i+1);
        }
        
        return answer;
    }
}