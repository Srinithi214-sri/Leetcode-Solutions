class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr1.length;i++){
            map.put(arr1[i],map.getOrDefault(arr1[i],0)+1);
        }
        int[] res=new int[arr1.length];
        int h=0;
        for(int x:arr2){
            int val=x;
            int ind=map.get(val);
            for(int i=0;i<ind;i++){
                res[h]=x;
                h++;
            }
            map.remove(x);
        }
        Arrays.sort(arr1);
        for(int x:arr1){
            if(map.containsKey(x)){
                res[h]=x;
                h++;
            }
        }
        return res;
        
    }
}
