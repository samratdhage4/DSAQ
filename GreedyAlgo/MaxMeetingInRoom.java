import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/*Maximum Meetings in One Room
Given two arrays s[] and f[], where s[i] and f[i] denote the start time and finish 
time of the ith meeting, respectively. There is only one meeting room. A meeting can 
be scheduled only if its start time is strictly greater than the finish time of the
previously selected meeting.

Find the maximum number of meetings that can be scheduled in the room such that no two 
selected meetings overlap. Return the indices (1-based) of the selected meetings in sorted 
(increasing) order.

Note: If multiple schedules are possible, prefer meetings with earlier finish times. 
If two meetings have the same finish time, prefer the meeting with the smaller index.

Examples:
Input: s[] = [1, 3, 0, 5, 8, 5], f[] = [2, 4, 6, 7, 9, 9] 
Output: [1, 2, 4, 5]
Explanation: We can attend the 1st meeting from (1 to 2), then the 2nd meeting from (3 to 4), then the 4th meeting from (5 to 7), and the last meeting we can attend is the 5th from (8 to 9). It can be shown that this is the maximum number of meetings we can attend.

Input: s[] = [3], f[] = [7]
Output: [1]
Explanation: Since there is only one meeting, we can attend the meeting.
Constraints:

1 ≤ s.size() ≤ 105
f.size() = s.size()
0 ≤ s[i] ≤ f[i] ≤ 109 */

public class MaxMeetingInRoom {

    public ArrayList<Integer> maxMeetings(int[] s, int[] f) {
        
        ArrayList<Integer> ans = new ArrayList<>();
        int n=s.length;
        if(n==0) return ans;
        int[][] arr= new int[n][3];
        
        for(int i=0;i<n;i++)
        {
            arr[i][0]=s[i];
            arr[i][1]=f[i];
            arr[i][2]=i+1;
            
        }
        
        Arrays.sort(arr,(a,b)->  Integer.compare(a[1],b[1]));
        
        int freeTime=arr[0][1];
        ans.add(arr[0][2]);
        
        for(int i=1;i<n;i++)
        {
            if(arr[i][0]>freeTime)
            {
              ans.add(arr[i][2]);
              freeTime=arr[i][1];
              
            }
        }
        Collections.sort(ans);
        return ans;
    }


public static void main(String[] args) {

        MaxMeetingInRoom obj = new MaxMeetingInRoom();

        // Test Case 1
        int[] s1 = {1, 3, 0, 5, 8, 5};
        int[] f1 = {2, 4, 6, 7, 9, 9};

        System.out.println("Test Case 1: "
                + obj.maxMeetings(s1, f1));


        // Test Case 2
        int[] s2 = {3};
        int[] f2 = {7};

        System.out.println("Test Case 2: "
                + obj.maxMeetings(s2, f2));


        // Test Case 3: All meetings overlap
        int[] s3 = {1, 2, 3, 4};
        int[] f3 = {5, 6, 7, 8};

        System.out.println("Test Case 3: "
                + obj.maxMeetings(s3, f3));


        // Test Case 4: No meetings overlap
        int[] s4 = {1, 3, 5, 7};
        int[] f4 = {2, 4, 6, 8};

        System.out.println("Test Case 4: "
                + obj.maxMeetings(s4, f4));


        // Test Case 5: Same finish times
        int[] s5 = {1, 2, 3, 4};
        int[] f5 = {5, 5, 6, 7};

        System.out.println("Test Case 5: "
                + obj.maxMeetings(s5, f5));


        // Test Case 6: Different finish times
        int[] s6 = {5, 1, 8, 0, 9};
        int[] f6 = {7, 2, 10, 6, 11};

        System.out.println("Test Case 6: "
                + obj.maxMeetings(s6, f6));

}
    
}
