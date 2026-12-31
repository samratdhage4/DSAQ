
import java.util.Arrays;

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
