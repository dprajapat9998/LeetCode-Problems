class Solution {
    public int minimumBuckets(String s) {
        int count=0;
        // StringBuilder sb = new StringBuilder(s);
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='H'){
                // if(i-1 >=0 && sb.charAt(i-1)=='F'){
                //     continue;
                // }
                if(i+1 < s.length() && s.charAt(i+1)=='.'){
                    count++;
                    i+=2;
                    // sb.setCharAt(i+1,'F');
                }else if(i-1 >=0 && s.charAt(i-1)=='.'){
                    count++;
                    // sb.setCharAt(i-1,'F');
                }else{
                    return -1;
                }
            }
        }
        return count;
    }
}