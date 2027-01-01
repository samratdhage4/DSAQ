/*57. Insert Interval
You are given an array of non-overlapping intervals intervals w
here intervals[i] = [starti, endi] represent the start and 
the end of the ith interval and intervals is sorted in ascending order by starti. 
You are also given an interval newInterval = [start, end] that represents the start and
end of another interval.

Two intervals are considered overlapping if they share at least one point.

Insert newInterval into intervals such that intervals is still sorted in ascending order 
by starti and intervals still does not have any overlapping intervals 
(merge overlapping intervals if necessary).
Return intervals after the insertion.
Note that you don't need to modify intervals in-place. You can make a new array and return it.

 

Example 1:
Input: intervals = [[1,3],[6,9]], newInterval = [2,5]
Output: [[1,5],[6,9]]

Example 2:
Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
Output: [[1,2],[3,10],[12,16]]
Explanation: Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].
 

Constraints:
0 <= intervals.length <= 104
intervals[i].length == 2
0 <= starti <= endi <= 105
intervals is sorted by starti in ascending order.
newInterval.length == 2
0 <= start <= end <= 105 */


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



public class InsertInterval {

    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> ans = new ArrayList<>();

        int start = newInterval[0];
        int end = newInterval[1];

        int n = intervals.length;
        int i = 0;

        // Step 1: Add intervals that come before newInterval
        while (i < n && intervals[i][1] < start) {
            ans.add(intervals[i]);
            i++;
        }

        // Step 2: Merge overlapping intervals
        while (i < n && intervals[i][0] <= end) {

            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);

            i++;
        }

        // Add merged interval
        ans.add(new int[]{start, end});

        // Step 3: Add remaining intervals
        while (i < n) {
            ans.add(intervals[i]);
            i++;
        }

        // Convert List to 2D array
        return ans.toArray(new int[ans.size()][]);
    }

    // Main method for testing
    public static void main(String[] args) {

        InsertInterval obj = new InsertInterval();

        // Test Case 1
        int[][] intervals1 = {
            {1, 3},
            {6, 9}
        };

        int[] newInterval1 = {2, 5};

        int[][] result1 = obj.insert(intervals1, newInterval1);

        System.out.println("Test Case 1:");
        System.out.println(Arrays.deepToString(result1));


        // Test Case 2
        int[][] intervals2 = {
            {1, 2},
            {3, 5},
            {6, 7},
            {8, 10},
            {12, 16}
        };

        int[] newInterval2 = {4, 8};

        int[][] result2 = obj.insert(intervals2, newInterval2);

        System.out.println("\nTest Case 2:");
        System.out.println(Arrays.deepToString(result2));


        // Test Case 3: Empty intervals
        int[][] intervals3 = {};

        int[] newInterval3 = {5, 7};

        int[][] result3 = obj.insert(intervals3, newInterval3);

        System.out.println("\nTest Case 3:");
        System.out.println(Arrays.deepToString(result3));
    }
}
