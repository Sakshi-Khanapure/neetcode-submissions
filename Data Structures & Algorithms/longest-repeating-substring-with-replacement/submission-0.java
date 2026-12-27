class Solution {
    public int characterReplacement(String s, int k) {
      int count[]=new int[26];  
      int l=0,longest=0;
      for(int r=0;r<s.length();r++)
      {
        count[s.charAt(r)-'A']++;

        while((r-l+1)-getMaxCount(count)>k)
        {
            count[s.charAt(l)-'A']--;
            l++;
        }
        longest=Math.max(longest,r-l+1);
      
      }
        return longest;
    }
    public int getMaxCount(int[]count)
    {
        int max=0;
        for(int n:count)
        {
            max=Math.max(max,n);
        }
        return max;
    }
}
