class Solution {
    public long solution(int k, int d) {
        long answer = 0;
        
        int yMax = d / k;
        
        // k*a는 x좌표
        int a = d / k + 1;
        answer += a;
        // System.out.println("높이 : " + '0' + ", x 갯수 : " + (a));
        // k*i는 y좌표
        for (int i = 1; i <= yMax; i++) {
            while (!(ok(a*k, i*k, d)))
                a--;
            answer += (a+1);
            // System.out.println("높이 : " + i*k + ", x 갯수 : " + (a+1));
        }
        
        return answer;
    }
    
    private boolean ok (int a, int b, int d) {
        if ((long)d*d >= (long)a*a + (long)b*b)
            return true;
        else
            return false;
    }
}