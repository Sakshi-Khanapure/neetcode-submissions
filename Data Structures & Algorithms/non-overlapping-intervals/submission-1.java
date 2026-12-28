class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int k=1;
        Arrays.sort(intervals,(a,b)->a[1]-b[1]);
        int[]curr=intervals[0];
        for(int i=0;i<intervals.length;i++)
        {
            if(intervals[i][0]>=curr[1])
            {
                k++;
                curr[1]=intervals[i][1];
            }
        }
        return intervals.length-k;
    }
}
