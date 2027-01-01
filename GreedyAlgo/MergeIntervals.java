
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*56. Merge Intervals

Given an array of intervals where intervals[i] = [starti, endi],
merge all overlapping intervals, and return an array of the 
non-overlapping intervals that cover all the intervals in the input.

Example 1:
Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].

Example 2:
Input: intervals = [[1,4],[4,5]]
Output: [[1,5]]
Explanation: Intervals [1,4] and [4,5] are considered overlapping.

Example 3:
Input: intervals = [[4,7],[1,4]]
Output: [[1,7]]
Explanation: Intervals [1,4] and [4,7] are considered overlapping.
 

Constraints:
1 <= intervals.length <= 104
intervals[i].length == 2
0 <= starti <= endi <= 104 */

public class MergeIntervals {

    public int[][] merge(int[][] intervals) {

        int n = intervals.length;

        List<List<Integer>> ans = new ArrayList<>();

        // Step 1: Sort intervals based on starting time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: Initialize start and end
        int start = intervals[0][0];
        int end = intervals[0][1];

        // Step 3: Traverse intervals
        for (int i = 1; i < n; i++) {

            if (intervals[i][0] <= end) {

                // Merge overlapping intervals
                end = Math.max(end, intervals[i][1]);

            } else {

                // Add previous merged interval
                ans.add(Arrays.asList(start, end));

                // Update start and end
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        // Add the last merged interval
        ans.add(Arrays.asList(start, end));

        // Step 4: Convert List to 2D array
        int[][] arr = new int[ans.size()][2];

        for (int i = 0; i < ans.size(); i++) {

            arr[i][0] = ans.get(i).get(0);
            arr[i][1] = ans.get(i).get(1);
        }

        return arr;
    }

    // Main method
    public static void main(String[] args) {

        MergeIntervals obj = new MergeIntervals();

        // Test Case 1
        int[][] intervals1 = {
            {1, 3},
            {2, 6},
            {8, 10},
            {15, 18}
        };

        int[][] result1 = obj.merge(intervals1);

        System.out.println("Test Case 1:");
        System.out.println(Arrays.deepToString(result1));


        // Test Case 2
        int[][] intervals2 = {
            {1, 4},
            {4, 5}
        };

        int[][] result2 = obj.merge(intervals2);

        System.out.println("\nTest Case 2:");
        System.out.println(Arrays.deepToString(result2));


        // Test Case 3
        int[][] intervals3 = {
            {4, 7},
            {1, 4}
        };

        int[][] result3 = obj.merge(intervals3);

        System.out.println("\nTest Case 3:");
        System.out.println(Arrays.deepToString(result3));
    }
}
