/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {

    if (intervals == null || intervals.isEmpty()) return 0;

    Collections.sort(intervals, (a,b)->     Integer.compare(a.start,b.start));
     PriorityQueue<Integer> minHeap = new PriorityQueue<>();

    for (Interval interval : intervals) {
            if (!minHeap.isEmpty() && interval.start >= minHeap.peek()) {
                minHeap.poll(); // Reuse the room that freed up earliest
            }
            minHeap.offer(interval.end);
        }

        return minHeap.size();
    }
}
