class Solution {
    public int solution(int n) {
        int answer = n+1;
        
        int tmp = count(n);
        while (count(answer) != tmp) {
            answer++;
        }
        
        return answer;
    }
    
    private int count(int num) {
        int c = 0;
        int i = 1;
        while (i < num)
            i *= 2;
        // System.out.println("i : " + i);
        while (num > 0) {
            if (num >= i) {
                c++;
                num -= i;
                // System.out.print('1');
            } else 
                // System.out.print('0');
            // System.out.println(", i = " + i + ", num = " + num);
            i /= 2;
        }

        return c;
    }
}