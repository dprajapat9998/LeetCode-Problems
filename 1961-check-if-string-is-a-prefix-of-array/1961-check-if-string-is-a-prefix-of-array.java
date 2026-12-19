class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        
        for(int k=0;k<words.length;k++){
            for(int l=0;l<words[k].length();l++){
                if(i>=s.length() && l!=0){
                    return false;
                }
                if(i>=s.length()){
                    break;
                }
                if(s.charAt(i++)!=words[k].charAt(l)){
                    return false;
                }
            }
        }
        if(i<s.length()){
            return false;
        }
        return true;
    }
}