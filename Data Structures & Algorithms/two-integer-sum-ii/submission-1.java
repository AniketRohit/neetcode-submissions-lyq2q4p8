class Solution {
 public int[] twoSum(int[] arr, int target) {
        int l = arr.length;
        Map<Integer, Integer> map = new HashMap<>();
       
        for(int i=0;i<l;i++){
            int tmp = target-arr[i];
            if(map.containsKey(tmp)){
                return new int[]{map.get(tmp),i+1};
            }
            map.put(arr[i],i+1);
        }
        return new int[0];
    }
}
