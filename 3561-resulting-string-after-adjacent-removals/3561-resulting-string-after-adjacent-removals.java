class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(stack.isEmpty()){
                stack.add(s.charAt(i));
            }else{
                char ch = stack.peek();
                if(s.charAt(i)-ch==1 || s.charAt(i)-ch==-1 || s.charAt(i)-ch==25 || s.charAt(i)-ch==-25 ){
                    stack.pop();
                }else{
                     stack.add(s.charAt(i));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}