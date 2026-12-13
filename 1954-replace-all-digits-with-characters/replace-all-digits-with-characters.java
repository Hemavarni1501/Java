class Solution {
    public String replaceDigits(String s) {
        String st = "";
        for (int i = 0; i < s.length(); i++) {
            char y = s.charAt(i);
            int n = (int) y;
            if (n < 97 || n > 122) {
                int p = (int) s.charAt(i - 1);
                int m = y - '0';
                y = (char) (p + m);
            }
            st += y;
        }
        return st;
    }
}