import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = check(s, 1);
        
        for(int i = 2; i <= s.length()/2; i++) {
            int tmp = check(s, i);
            if (answer > tmp)
                answer = tmp;
        }
        
        return answer;
    }
    
    // 문자열과 자르는 길이를 넣으면 압축 완료 시 갯수 반환
    private int check(String s, int n) {
        int count = n;
        String tmp1 = s.substring(0, n);
        
        // StringBuilder sb = new StringBuilder();
        // sb.append(tmp1);
            
        for (int i = 1; i < s.length()/n; i++) {
            String tmp2 = s.substring(i*n, (i+1)*n);
            if (tmp1.equals(tmp2)) {
                
                int c = 1;
                
                while(tmp1.equals(tmp2)) {
                    i++;
                    c++;
                    if((i+1)*n > s.length())
                        break;
                    tmp2 = s.substring(i*n, (i+1)*n);
                }
                
                i--;
                count += Integer.toString(c).length();
                
                // sb.append(c);
                
                continue;
            }
            tmp1 = tmp2;
            count += n;
            
            // sb.append(tmp2);
        }
        
        // System.out.println(sb.toString());
        count += s.length() % n;
        
        return count;
    }
}