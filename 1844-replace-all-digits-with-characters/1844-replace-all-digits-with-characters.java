class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int ch=s.charAt(0);
        for(int i=0;i<s.length();i++ ){
            if(i%2==0){
                sb.append(s.charAt(i));
                ch=s.charAt(i);
            }else{
                int index = s.charAt(i)-'0';
                char c = (char) (ch + index);
                sb.append(c);
            }
        }
        return sb.toString();
    }
}