class Solution {
    public int solution(String dirs) {
        int answer = 0;
        
        boolean[][][][] visited = new boolean[11][11][11][11];
        
        int x = 0, y = 0;
        
        for (int i = 0; i < dirs.length(); i++) {
            if (dirs.charAt(i) == 'L') {
                if (x-1 < -5)
                    continue;
                if (!visited[x+5][y+5][x-1+5][y+5]) {
                    answer++;
                    visited[x+5][y+5][x-1+5][y+5] = true;
                    visited[x-1+5][y+5][x+5][y+5] = true;
                }
                x--;
            } else if (dirs.charAt(i) == 'D') {
                if (y-1 < -5)
                    continue;
                if (!visited[x+5][y+5][x+5][y-1+5]) {
                    answer++;
                    visited[x+5][y+5][x+5][y-1+5] = true;
                    visited[x+5][y-1+5][x+5][y+5] = true;
                }
                y--;
            } else if (dirs.charAt(i) == 'U') {
                if (y+1 > 5)
                    continue;
                if (!visited[x+5][y+5][x+5][y+1+5]) {
                    answer++;
                    visited[x+5][y+5][x+5][y+1+5] = true;
                    visited[x+5][y+1+5][x+5][y+5] = true;
                }
                y++;
            } else {
                if (x+1 > 5)
                    continue;
                if (!visited[x+5][y+5][x+1+5][y+5]) {
                    answer++;
                    visited[x+5][y+5][x+1+5][y+5] = true;
                    visited[x+1+5][y+5][x+5][y+5] = true;
                }
                x++;
            }
            
            // System.out.println("x : " + x + ", y : " + y + ", answer = " + answer);
        }
        
        return answer;
    }
}