import java.util.Arrays;
/*Shortest Job first
The shortest job first (SJF) or shortest job next, is a scheduling policy that selects 
the waiting process with the smallest execution time to execute next. Given an array of 
integers bt[] of size n. Array bt[] denotes the burst time of each process. Calculate the 
average waiting time of all the processes and return the nearest integer which is smaller 
or equal to the output.

Note: Consider all process are available at time 0.

Examples:

Input: bt[] = [4,3,7,1,2]
Output: 4
Explanation: After sorting burst times by shortest job policy, calculated average waiting time is 4.

Input: bt[] = [1,2,3,4]
Output: 2
Explanation: After sorting burst times by shortest job policy, calculated average waiting time is 2.

Constraints:
1 <= n <= 105
1 <= arr[i] <= 105

Expected Complexities
Time Complexity: O(n log n)
Auxiliary Space: O(1) */

class solution
{
    static int AWTime(int[] arr)
    {
        int total=0;
        int wt=0;
        int n=arr.length;
        Arrays.sort(arr);

        for(int i=0;i<n;i++)
        {
            wt+=total;
            total+=arr[i];
        }

        return wt/n;
    }
}
public class ShortestJobFirst extends solution {
    
    public static void main(String[] args) {
        
        
        System.out.println("Test Case 1:{4,3,7,1,2}:-"+AWTime(new int[]{4,3,7,1,2}));
        System.out.println("Test Case 1:{1,2,3,4}:-"+AWTime(new int[]{1,2,3,4}));
    }

}
