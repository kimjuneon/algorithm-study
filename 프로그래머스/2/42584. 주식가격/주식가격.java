class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];
        
        answer[prices.length-1] = 0;
        for (int i = 0; i < prices.length-1; i++) {
            int count = 1;
            for (int j = i+1; j < prices.length; j++) {
                if (prices[j] < prices[i]) {
                    answer[i] = count;
                    break;
                }
                if (j == prices.length-1)
                    answer[i] = count;
                count++;
            }
        }
        
        return answer;
    }
}