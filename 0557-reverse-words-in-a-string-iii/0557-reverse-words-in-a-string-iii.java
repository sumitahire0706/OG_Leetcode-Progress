class Solution {
    public String reverseWords(String s) {
        int k = 0, m = 0;
        String rev = "";
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == ' ') {
                m = i - 1;
                while(m >= k) {
                    rev += s.charAt(m);
                    m--;
                }
                k = i + 1;
                rev += ' ';
            }
        }
        m = s.length() - 1;
        while(m >= k) {
            rev += s.charAt(m);
            m--;
        }
        return rev;
    }
}