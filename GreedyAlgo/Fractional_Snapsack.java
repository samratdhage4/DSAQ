import java.util.*;

/**
 Fractional Knapsack

Given two arrays, val[] and wt[] , representing the values and weights of items,
 and an integer capacity representing the maximum weight a knapsack can hold.

Find the maximum total value that can be achieved by putting items in the knapsack. 
You are allowed to break items into fractions if necessary.

Return the result as a double, rounded to 6 decimal places.

Examples :

Input: val[] = [60, 100, 120], wt[] = [10, 20, 30], capacity = 50
Output: 240.000000
Explanation: By taking items of weight 10 and 20 kg and 2/3 fraction of 30 kg. Hence total price will be 60+100+(2/3)(120) = 240
Input: val[] = [500], wt[] = [30], capacity = 10
Output: 166.670000
Explanation: Since the item’s weight exceeds capacity, we take a fraction 10/30 of it, yielding value 166.670000.
Constraints:

1 ≤ val.size() ≤ 105
1 ≤ val[i], wt[i] ≤ 104
1 ≤ capacity ≤ 109
wt.size() = val.size()
 */
public class Fractional_Snapsack {

    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {

        int n = val.length;
        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) ->
            Double.compare(
                (double) val[b] / wt[b],
                (double) val[a] / wt[a]
            )
        );

        double ans = 0.0;

        for (int i = 0; i < n; i++) {

            int index = idx[i];

            if (capacity >= wt[index]) {
                ans += val[index];
                capacity -= wt[index];
            } else {
                ans += ((double) val[index] / wt[index]) * capacity;
                break;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] val = new int[n];
        int[] wt = new int[n];

        for (int i = 0; i < n; i++) {
            val[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            wt[i] = sc.nextInt();
        }

        int capacity = sc.nextInt();

        Fractional_Snapsack obj = new Fractional_Snapsack();

        System.out.println(
            obj.fractionalKnapsack(val, wt, capacity)
        );

        sc.close();
    }
}
