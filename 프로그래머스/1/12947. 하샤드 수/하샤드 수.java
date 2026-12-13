class Solution {
    public boolean solution(int x) {
        String str = Integer.toString(x);
        String[] arr = str.split("");
        int num = 0;
        for (String s : arr)
            num += Integer.parseInt(s);
        
        return x%num == 0;
    }
}