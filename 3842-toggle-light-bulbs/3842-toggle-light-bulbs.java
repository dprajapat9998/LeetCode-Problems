class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        Arrays.fill(arr,-1);
        for(int i=0;i<bulbs.size();i++){
            arr[bulbs.get(i)] = -arr[bulbs.get(i)];
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(arr[i]==1){
                list.add(i);
            }
        }
        return list;
    }
}