class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs.get(i)]==0){
                arr[bulbs.get(i)]=1;
            }else{
                arr[bulbs.get(i)]=0;
            }
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                list.add(i);
            }
        }
        return list;
    }
}