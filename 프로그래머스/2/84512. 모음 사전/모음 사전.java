class Solution {
    public int solution(String word) {
        int answer = 1;
        
        String s = "A";
        while (true) {
            if (s.equals(word))
                break;
            if (s.length() > 4) {
                for (int i = s.length()-1; i >= 0; i--) {
                    if (s.charAt(i) == 'A') {
                        s = s.substring(0,i) + 'E' + ((i != s.length()-1) ? s.substring(i+1,s.length()) : "");
                        break;
                    }
                    if (s.charAt(i) == 'E') {
                        s = s.substring(0,i) + 'I' + ((i != s.length()-1) ? s.substring(i+1,s.length()) : "");
                        break;
                    }
                    if (s.charAt(i) == 'I') {
                        s = s.substring(0,i) + 'O' + ((i != s.length()-1) ? s.substring(i+1,s.length()) : "");
                        break;
                    }
                    if (s.charAt(i) == 'O') {
                        s = s.substring(0,i) + 'U' + ((i != s.length()-1) ? s.substring(i+1,s.length()) : "");
                        break;
                    }
                    if (s.charAt(i) == 'U') {
                        int tmp = i;
                        while (s.charAt(tmp) == 'U')
                            tmp--;
                        if (s.charAt(tmp) == 'A') {
                            s = s.substring(0,tmp) + 'E';
                            break;
                        }
                        if (s.charAt(tmp) == 'E') {
                            s = s.substring(0,tmp) + 'I';
                            break;
                        }
                        if (s.charAt(tmp) == 'I') {
                            s = s.substring(0,tmp) + 'O';
                            break;
                        }
                        if (s.charAt(tmp) == 'O') {
                            s = s.substring(0,tmp) + 'U';
                            break;
                        }
                    }
                }
                answer++;
                // System.out.println(s);
                continue;
            }
            s = s + 'A';
            answer++;
            // System.out.println(s);
        }
        
        return answer;
    }
}