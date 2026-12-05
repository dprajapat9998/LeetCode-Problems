class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(sb.length()==0){
                sb.append(s.charAt(i));
            }else{
                char c = sb.charAt(sb.length()-1);
                int value = Math.abs(c-s.charAt(i));
                if(value==1 || value ==25){
                    sb.deleteCharAt(sb.length()-1);
                }else{
                    sb.append(s.charAt(i));
                }
            }
        }
        return sb.toString();
    }
}