class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int max2=-1;
        for(int i=0;i<s.length();i++){
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                continue;
            }
                int num = s.charAt(i)-'0';
                if(max<num){
                    max2=max;
                    max=num; 
                }else if(num>max2 && num<max){
                    max2=num;
                }
            
        }
        return max2;
    }
}