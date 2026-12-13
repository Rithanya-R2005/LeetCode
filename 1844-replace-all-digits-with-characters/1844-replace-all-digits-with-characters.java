class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        int n=s.length();
        for(int i=1;i<n;i=i+2){
            char c=s.charAt(i-1);
            int ch_digit=c-'a'+1;
            int d=(int)s.charAt(i)-'0';
            d=d + ch_digit + 97 - 1;
            char res=(char)d;
            sb.setCharAt(i,res);
        }
        return sb.toString();
    }
}