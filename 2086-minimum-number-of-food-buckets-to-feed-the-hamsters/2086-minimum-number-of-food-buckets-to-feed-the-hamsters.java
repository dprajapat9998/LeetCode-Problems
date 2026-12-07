class Solution {
    public int minimumBuckets(String s) {
        int count=0;
        StringBuilder sb = new StringBuilder(s);
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='H'){
                // if(i-1 >=0 && sb.charAt(i-1)=='F'){
                //     continue;
                // }
                if(i+1 < sb.length() && sb.charAt(i+1)=='.'){
                    count++;
                    i+=2;
                    // sb.setCharAt(i+1,'F');
                }else if(i-1 >=0 && sb.charAt(i-1)=='.'){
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