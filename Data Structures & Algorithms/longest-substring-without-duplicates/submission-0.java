class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        char[] c = s.toCharArray();
        int n = c.length;

        int i=0;
        int j=0;
        int mx=0;
        while(j<n){
            //Set<Character> set = new HashSet<>();
            char ch = c[j];
            if(set.contains(ch)){
                set.remove(c[i]);
                i++;
            }else{
                set.add(ch);
                mx = Math.max(mx,j-i+1);
                j++;
            }
        }
        return mx;
    }
}
