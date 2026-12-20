class Solution {
    int solution(int[][] land) {
        int answer = 0;

        int[][] dp = new int[land.length][4];
        for (int i = 0; i < 4; i++) {
            dp[0][i] = land[0][i];
        }
        
        // 각 행
        for (int i = 1; i < land.length; i++) {
            // 각 열
            for (int j = 0; j < 4; j++) {
                // 각 직전 dp 확인해서 최댓값
                for (int k = 0; k < 4; k++) {
                    if (j == k)
                        continue;
                    if (dp[i][j] < dp[i-1][k] + land[i][j])
                        dp[i][j] = dp[i-1][k] + land[i][j];
                }
            }
        }
        
        for (int i = 0; i < 4; i++)
            if (dp[land.length-1][i] > answer)
                answer = dp[land.length-1][i];

        return answer;
    }
}