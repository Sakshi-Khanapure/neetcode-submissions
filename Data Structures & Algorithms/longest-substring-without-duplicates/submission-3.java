class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLen=0;
        HashSet<Character> window=new HashSet<>();
        int l=0,r=0;
        while(r<s.length())
        {
            while(window.contains(s.charAt(r)))
            {
        
                window.remove(s.charAt(l));
                        l++;
            }
            window.add(s.charAt(r));
            maxLen=Math.max(maxLen,r-l+1);       
            r++;
         
        }
        return maxLen;
    }
}
