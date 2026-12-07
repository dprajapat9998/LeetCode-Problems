class Solution {
    public int minimumBuckets(String s) {
        int count=0;
       
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='H'){
                if(i+1 < s.length() && s.charAt(i+1)=='.'){
                    count++;
                    i+=2;
                }else if(i-1 >=0 && s.charAt(i-1)=='.'){
                    count++;
                    
                }else{
                    return -1;
                }
            }
        }
        return count;
    }
}