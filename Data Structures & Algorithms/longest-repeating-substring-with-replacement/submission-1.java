class Solution {
    public int characterReplacement(String s, int k) {
        return characterReplacement1(s,k);
    }
    public static int characterReplacement1(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        int l = s.length();
        if(l <= 1)return l;
        int left = 0,right=0;
        int maxCount = 0,ans = 1;
        while(left <= right && right < l){
            char ch = s.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)+1);
            maxCount = Math.max(maxCount,map.get(ch));
            if(right - left + 1 - maxCount > k){
                char remove = s.charAt(left);
                map.put(remove,map.get(remove)-1);
                left++;
            }else {
                ans = Math.max(ans, right - left + 1);
            }
            right++;
        }
        return ans ;
    }
}
