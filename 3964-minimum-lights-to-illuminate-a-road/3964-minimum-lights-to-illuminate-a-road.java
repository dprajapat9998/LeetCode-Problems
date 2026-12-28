class Solution {
    public int minLights(int[] l) {
        int[] arr = new int[l.length];
        for(int i=0;i<l.length;i++){
            if(l[i]!=0){
                int start = Math.max(0,i-l[i]);
                int end =Math.min(l.length-1,i+l[i]);
                if(arr[start]==1 && arr[end]==1){
                    continue;
                }
                while(start<=end){
                    arr[start++]=1;
                    arr[end--]=1;
                }
            }
        }
        int count=0;
        int counter=0;
        for(int i=0;i<arr.length;i++){
            // System.out.println(count);
            if(arr[i]!=0 && counter!=0){
                counter=0;
                count++;
            }else if(counter==2){
                counter=0;
                count++;
            }else if(arr[i]==0){
                counter++;
            }
        }
        if(counter!=0){
            count++;
        }
        return count;
    }
}