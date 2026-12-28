class Solution {
    public String solution(String my_string, String letter) {
        String answer = "";
        
        for (int i = 0; i < my_string.length(); i++) {
            if (my_string.charAt(i) == letter.charAt(0)) {
                my_string = my_string.substring(0,i) + my_string.substring(i+1,my_string.length());
            i--;
            }
        }
        
        return my_string;
    }
}