package Greedy;
import java.util.*;
import java.util.Collections;
// import java.util.Scanner;

public class Greedy {

    // select max Activity
    public static ArrayList<Integer> selsectAct(int[] start, int[] end) {
        // end time basic sort
        ArrayList<Integer> ans = new ArrayList<>();

        ans.add(0);
        int lastEnd = end[0];

        for (int i = 1; i < end.length; i++) {
            if (start[i] >= lastEnd) {
                // act. select

                ans.add(i);
                lastEnd = end[i];
            }
        }
        return ans;
    }

    // Fractional knapsack
    public static void knapsack(int[] val, int[] weight, int W) {
        double ratio[][] = new double[val.length][2];
        // 0th col =>idx , 1st col =>ratio

        for (int i = 0; i < val.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i] / (double) weight[i];
        }
        // ascending order
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int capacity = W;
        int finalVal = 0;

        for (int i = ratio.length - 1; i >= 0; i--) {
            int idx = (int) ratio[i][0];
            if (capacity >= weight[idx]) { // include full item

                finalVal += val[idx];
                capacity -= weight[idx];

            } else {
                // include fractional value
                finalVal += (ratio[i][1] * capacity);
                capacity = 0;
                break;
            }
        }
        System.out.println("final value = " + finalVal);
    }

    // min absolute value
    public static void minAbsvalue(int[] A, int[] B) {
        // sort both arrays
        Arrays.sort(A);
        Arrays.sort(B);

        int mindiff = 0;
        for (int i = 0; i < A.length; i++) {
            mindiff += Math.abs(A[i] - B[i]);
        }
        System.out.println("min absolute value = " + mindiff);
    }

    // max length Chain of pairs
    public static void maxlengthChain(int[][] pairs) {
        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));

        int chainLen = 1;
        int chainEnd = pairs[0][1]; // last selected pair end //chain end

        for (int i = 0; i < pairs.length; i++) {
            if (pairs[i][0] > chainEnd) {
                chainLen++;
                chainEnd = pairs[i][1];
            }
        }
        System.out.println("max length of chain = " + chainLen);
    }

    // total (min) coins used
    public static void minCoins(Integer[] coins) {
        // sort
        Arrays.sort(coins, Comparator.reverseOrder());

        int countOfcoins = 0;
        int amount = 590;
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < coins.length; i++) {
            if (coins[i] <= amount) {
                while (coins[i] <= amount) {
                    countOfcoins++;
                    ans.add(coins[i]);
                    amount -= coins[i];
                }
            }
        }

        System.out.println("total (min) coins used = " + countOfcoins);

        for (int i = 0; i < ans.size(); i++) {
            System.out.print(ans.get(i) + " ");
        }
    }

    // Jobs class
    static class Job {
        int id;
        int deadline;
        int profit;

        public Job(int i, int d, int p) {
            id = i;
            deadline = d;
            profit = p;
        }

    }

    // Job sequence Problem
    public static void Jobseq(int[][] jobsInfo) {
        ArrayList<Job> jobs = new ArrayList<>();

        for (int i = 0; i < jobsInfo.length; i++) {
            jobs.add(new Job(i, jobsInfo[i][0], jobsInfo[i][1]));
        }

        Collections.sort(jobs, (obj1, obj2) -> obj2.profit - obj1.profit);
        // descending order sort

        ArrayList<Integer> seq = new ArrayList<>();
        int time = 0;
        for (int i = 0; i < jobs.size(); i++) {
            Job curr = jobs.get(i);
            if (curr.deadline > time) {
                seq.add(curr.id);
                time++;
            }
        }

        // print
        System.out.println("max jobs = " + seq.size());
        for (int i = 0; i < seq.size(); i++) {
            System.out.print(seq.get(i) + " ");
        }
        System.out.println();
    }

    // Chocola problem (Hard) Importent pro.
    public static void Chocola(Integer[] costHor, Integer[] costVer) {
        // sort in Descending order
        Arrays.sort(costHor, Collections.reverseOrder());
        Arrays.sort(costVer, Collections.reverseOrder());

        int h = 0, v = 0;
        int hp = 1, vp = 1;
        int cost = 0;

        while (h < costHor.length && v < costVer.length) {
            if (costVer[v] <= costHor[h]) { // horizontal cut
                cost += (costHor[h] * vp);
                hp++;
                h++;
            } else { // vertical cut
                cost += (costVer[v] * hp);
                vp++;
                v++;
            }
        }

        while (h < costHor.length) { // remaining hoizontal cut
            cost += (costHor[h] * vp);
            hp++;
            h++;
        }

        while (v < costVer.length) { // remaining vertical cut
            cost += (costVer[v] * hp);
            vp++;
            v++;
        }

        System.out.println("min cost = " + cost);
    }

    public static void main(String[] args) {
        // your code goes here

    }

}
