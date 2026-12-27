class Solution {
    public int longestConsecutive(int[] nums) {
    if (nums.length == 0) return 0;
     HashSet<Integer> set =new HashSet<>();
     int maxCount=0;
     for(int num:nums)
     {
        set.add(num);
     } 
     for(int n:nums)
     {
        if(!set.contains(n-1))
        { int count=1;
          int curr=n;
          while(set.contains(curr+1))
          { count++;
            curr++;
          }
          maxCount=Math.max(maxCount,count);  
        }
     }  
     return maxCount;
    }
}
