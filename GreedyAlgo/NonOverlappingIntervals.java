
import java.util.Arrays;
/*435. Non-overlapping Intervals
Given an array of intervals intervals where intervals[i] = [starti, endi], return 
the minimum number of intervals you need to remove to make the rest of the intervals
 non-overlapping.

Note that intervals which only touch at a point are non-overlapping. For example, [1, 2] 
and [2, 3] are non-overlapping.

 
Example 1:
Input: intervals = [[1,2],[2,3],[3,4],[1,3]]
Output: 1
Explanation: [1,3] can be removed and the rest of the intervals are non-overlapping.

Example 2:
Input: intervals = [[1,2],[1,2],[1,2]]
Output: 2
Explanation: You need to remove two [1,2] to make the rest of the intervals non-overlapping.

Example 3:
Input: intervals = [[1,2],[2,3]]
Output: 0
Explanation: You don't need to remove any of the intervals since they're already non-overlapping.
 

Constraints:
1 <= intervals.length <= 105
intervals[i].length == 2
-5 * 104 <= starti < endi <= 5 * 104 */

public class NonOverlappingIntervals {

    public int eraseOverlapIntervals(int[][] intervals) {

        if (intervals == null || intervals.length == 0) {
            return 0;
        }

        int count = 0;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int freeTime = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            if (freeTime <= intervals[i][0]) {

                freeTime = intervals[i][1];

            } else {

                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        NonOverlappingIntervals obj = new NonOverlappingIntervals();

        // Test Case 1
        int[][] intervals1 = {
                { 1, 2 },
                { 2, 3 },
                { 3, 4 },
                { 1, 3 }
        };

        System.out.println("Test Case 1: "
                + obj.eraseOverlapIntervals(intervals1));

        // Test Case 2
        int[][] intervals2 = {
                { 1, 2 },
                { 1, 2 },
                { 1, 2 }
        };

        System.out.println("Test Case 2: "
                + obj.eraseOverlapIntervals(intervals2));

        // Test Case 3
        int[][] intervals3 = {
                { 1, 2 },
                { 2, 3 }
        };

        System.out.println("Test Case 3: "
                + obj.eraseOverlapIntervals(intervals3));

        // Test Case 4
        int[][] intervals4 = {
                { 1, 100 },
                { 11, 22 },
                { 1, 11 },
                { 2, 12 }
        };

        System.out.println("Test Case 4: "
                + obj.eraseOverlapIntervals(intervals4));

        // Test Case 5
        int[][] intervals5 = {
                { 1, 5 },
                { 2, 4 },
                { 3, 6 },
                { 5, 7 }
        };

        System.out.println("Test Case 5: "
                + obj.eraseOverlapIntervals(intervals5));

        // Test Case 6: Empty input
        int[][] intervals6 = {};

        System.out.println("Test Case 6: "
                + obj.eraseOverlapIntervals(intervals6));
    }
}
