class Solution {
    public boolean isAnagram(String s, String t) {
        int[]countS=new int[26];
        int[]countT=new int[26];
        if(s.length()!=t.length()) return false;
        for(char ch:s.toCharArray())
        {
            countS[ch-'a']++;
        }
         for(char ch:t.toCharArray())
        {
            countT[ch-'a']++;
        }
        for(int i=0;i<26;i++)
        {
            if(countS[i]!=countT[i])
            {
                return false;
            }
        }
        return true;
    }
}
