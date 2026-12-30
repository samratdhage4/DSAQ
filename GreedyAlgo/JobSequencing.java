import java.util.ArrayList;
import java.util.Arrays;

/*Job Sequencing Problem

Given two arrays: deadline[], and profit[], which represent a set of jobs, 
where each job is associated with a deadline, and a profit.

Each job takes 1 unit of time to complete, and only one job can be scheduled at a time.
Profit associated with a job is earned only if it is completed by its deadline.
Return the following two values:

Number of jobs selected for the maximum profit. 
The total maximum profit by completing those jobs.

Examples :
Input: deadline[] = [4, 1, 1, 1], profit[] = [20, 10, 40, 30]
Output: [2, 60]
Explanation: Job1 and Job3 can be done with maximum profit of 60 (20 + 40).

Input: deadline[] = [2, 1, 2, 1, 1], profit[] = [100, 19, 27, 25, 15]
Output: [2, 127]
Explanation: Job1 and Job3 can be done with maximum profit of 127 (100 + 27).

Input: deadline[] = [3, 1, 2, 2], profit[] = [50, 10, 20, 30]
Output: [3, 100]
Explanation: Job1, Job3 and Job4 can be completed with a maximum profit of 100 (50 + 20 + 30).

Constraints:
deadline.size() ≤ 105
1 ≤ deadline[i] ≤ deadline.size()
1 ≤ profit[i] ≤ 500
profit.size() = deadline.size()
 */

public class JobSequencing {
     public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
       
      int n=profit.length;
      int[][] job= new int[n][2];
      int maxD=0;

      for(int i=0;i<n;i++)
      {
        job[i][0]=deadline[i];
        job[i][1]=profit[i];
        maxD=Math.max(maxD, deadline[i]);
      }

      maxD=Math.min(maxD, n);
      boolean[] slot= new boolean[maxD+1];

      Arrays.sort(job, (a,b) -> b[1]-a[1] );

      int count=0;
      int maxProfit=0;

      for(int i=0;i<n;i++)
      {
        int d=job[i][0];

        for(int j=d;j>0;j--)
        {
            if(!slot[j])
            {
                slot[j]=true;
                count++;
                maxProfit+=job[i][1];
                break;
            }
        }
      }

      return new ArrayList<>(Arrays.asList(count,maxProfit));
      
     }   

     public static void main(String[] args) {
        
        JobSequencing j= new JobSequencing();

        ArrayList<Integer> ans= new ArrayList<>();
        ans=j.jobSequencing(new int[]{4,1,1,1}, new int[]{20,10,40,30});
        System.out.println(ans);
     }
}
