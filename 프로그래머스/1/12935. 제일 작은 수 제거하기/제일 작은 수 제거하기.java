class Solution {
    public int[] solution(int[] arr) {
        if(arr.length == 1)
            return new int[]{-1};
        
        int idx = 0;
        for (int i = 1; i < arr.length; i++)
            if(arr[i] < arr[idx])
                idx = i;
        int[] answer = new int[arr.length-1];
        boolean b = false;
        for (int i = 0; i < arr.length; i++) {
            if(i == idx){
                b = true;
                continue;
            }
            if(b)
                answer[i-1] = arr[i];
            else
                answer[i] = arr[i];
        }
        
        return answer;
    }
}