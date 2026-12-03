class Solution {
    public static int maxArea(int[] arr) {
        int l = arr.length;
        int left = 0, right = l-1;
        int maxArea = 0, area = 0;
        while(left<right){
            area = Math.min(arr[left], arr[right])*(right-left);
            maxArea = Math.max(maxArea, area);
            if(arr[left]<arr[right]){
                left++;
            }else if(arr[left]>arr[right]){
                right--;
            }else{
                left++;
                right--;
            }
        }
        return maxArea;
    }
}
