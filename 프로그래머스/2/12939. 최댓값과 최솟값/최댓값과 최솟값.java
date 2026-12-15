class Solution {
    public String solution(String s) {
        String answer = "";
        
        String[] arr = s.split(" ");
        int min = Integer.parseInt(arr[0]);
        int max = min;
        
        for (int i = 0; i < arr.length; i++) {
            int tmp = Integer.parseInt(arr[i]);
            if (min > tmp)
                min = tmp;
            if (max < tmp)
                max = tmp;
        }
        
        answer = min + " " + max;
        
        return answer;
    }
}