
//import java.util.*;

public class Array1 {

  // Update numbers

  public static void update(int marks[]) {
    for (int i = 0; i < marks.length; i++) {
      marks[i] = marks[i] + 1;
      System.out.print(marks[i] + " ");
    }
    System.out.println();
    
  }

  // Linear Search
  /*
   * public static int LinearSearch(int number[], int key) {
   * for (int i=0; i<number.length; i++) {
   * if ( number[i] == key ) {
   * return i ;
   * }
   * } return -1 ;
   * }
   * public static void main(String [] args) {
   * int number[] = {2, 4, 8, 6 ,10,86,14,16,24,7} ;
   * int key = 16;
   * int index = LinearSearch(number , key);
   * if (index == -1){
   * System.out.println("NOT FOUND") ;
   * } else {System.out.println("key is at index = " + index); }
   * }
   */

  // Largest Number
  /*
   * public static int getLargest (int numbers[]) {
   * int Largest = Integer.MIN_VALUE ; // -INFINITY
   * for(int i = 0; i<numbers.length ; i++) {
   * if (Largest<numbers[i] ) {
   * Largest = numbers[i] ;
   * }
   * } return Largest ;
   * }
   * public static void main(String [] args) {
   * int numbers[] = {8,99,44,56,31,33,6,8,865,0} ;
   * System.out.println("Largest number is " + getLargest( numbers) ); ;
   * }
   */

  // Binary Search

  public static int binarysearch(int numbers[], int key) {
    int start = 0, end = numbers.length - 1;

    while (start <= end) {
      int mid = (start + end) / 2;

      // compare with key
      if (numbers[mid] == key) {
        return mid;
      }
      if (numbers[mid] < key) { // right
        start = mid + 1;

      } else { // left
        end = mid - 1;
      }

    }
    return -1;

  }

  // Reverse
  public static void Reverse(int numbers[]) {
    int first = 0;
    int last = numbers.length - 1;
    while (first < last) {
      // swap
      int temp = numbers[last];
      numbers[last] = numbers[first];
      numbers[first] = temp;
      first++;
      last--;
    }

  }

  // pairs
  /*
   * public static void Pairs ( int numbers[]) {
   * int tp =0;
   * for(int i=0; i<numbers.length ; i++) {
   * int current = numbers[i] ; //3,4,5,1,6,7
   * for(int j = i+1; j<numbers.length ; j++) {
   * System.out.print("(" + current + "," + numbers[j] + ")" +" ") ;
   * tp++ ;
   * 
   * }
   * System.out.println();
   * } System.out.print("total pairs = " + tp) ;
   * }
   * 
   */

  // print sub Arrays
  public static void printSubArrays(int numbers[]) {
    int ts = 0;
    for (int i = 0; i < numbers.length; i++) {
      int start = i;
      for (int j = i; j < numbers.length; j++) {
        int end = j;
        for (int k = start; k <= end; k++) { // print krwane ke liye
          System.out.print(numbers[k] + " "); // subarrays
        }
        ts++;
        System.out.println();
      }
    }
    System.out.println();
    System.out.println(" total subArrays = " + ts);
  }

  // maxSubArraysum1 (Brut force)
  public static void maxSubArraysum1(int numbers[]) {
    int maxsum = Integer.MIN_VALUE;
    int currSum = 0;
    for (int i = 0; i < numbers.length; i++) {
      int start = i;
      for (int j = i; j < numbers.length; j++) {
        int end = j;

        currSum = 0;
        for (int k = start; k <= end; k++) {
          currSum += numbers[k];

        }
        System.out.println(currSum);
        if (maxsum < currSum) {
          maxsum = currSum;

        }
        System.out.println();
      }
    }

    System.out.println();

    System.out.println(" Maxsum = " + maxsum);
  }

  // maxSubArraysum2 (Prefix sum method)
  public static void maxSubArraysum2(int numbers[]) {
    int maxsum = Integer.MIN_VALUE;
    int currSum = 0;
    int prefix[] = new int[numbers.length];
    // ccalculate prefix array
    prefix[0] = numbers[0];
    for (int i = 1; i < prefix.length; i++) {
      prefix[i] = prefix[i - 1] + numbers[i];
    }

    for (int i = 0; i < numbers.length; i++) {
      int start = i;
      for (int j = i; j < numbers.length; j++) {
        int end = j;

        currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

        if (maxsum < currSum) {
          maxsum = currSum;

        }

      }
    }

    System.out.println(" Maxsum = " + maxsum);
  }

  // maxSubArraysum (Kadan's)
  public static void Kadanes(int numbers[]) {
    int mxs = Integer.MIN_VALUE;
    int cs = 0;

    for (int i = 0; i < numbers.length; i++) {
      cs = cs + numbers[i];
      if (cs < 0) {
        cs = 0;
      }
      mxs = Math.max(cs, mxs);
    }
    System.out.println("our max Subarray sum is =" + mxs);

  }

  // Print Sub array
  /*
   * public static void printSubArray (int numbers[]) {
   * int tn = 0 ;
   * int ts = 0 ;
   * for (int i =0; i<numbers.length ; i++) {
   * 
   * int start = i;
   * for (int j=i ; j<numbers.length ; j++) {
   * int end = j ;
   * for (int k=start ; k<=end ; k++ ) { // for print
   * System.out.print(numbers[k] + " ");
   * 
   * }
   * ts = ts + (i+j);
   * tn++ ;
   * System.out.println();
   * } System.out.println();
   * } System.out.println("total subarrays " + tn ) ;
   * System.out.println("total  " + ts ) ;
   * }
   * 
   */

  // TrappedWater
  public static int TrappedWater(int height[]) { // O(n)
    int n = height.length;
    // calc left max boundery
    int leftmax[] = new int[n];
    leftmax[0] = height[0];
    for (int i = 1; i < n; i++) {
      leftmax[i] = Math.max(height[i], leftmax[i - 1]);
    }
    // calc right max boundery
    int rightmax[] = new int[n];
    rightmax[n - 1] = height[n - 1];
    for (int i = n - 2; i >= 0; i--) {
      rightmax[i] = Math.max(height[i], rightmax[i + 1]);
    }
    int trappedwater = 0;
    // loop
    // find min level boundery
    for (int i = 0; i < n; i++) {
      int waterlevel = Math.min(leftmax[i], rightmax[i]);
      // trapped water
      trappedwater += waterlevel - height[i];
    }

    return trappedwater;

  }

  // Max profit of Stocks
  public static int buyAndsellprice(int prices[]) {
    int buyprice = Integer.MAX_VALUE;
   int maxprofit = 0;
    for (int i = 0; i < prices.length; i++) {
      if (buyprice < prices[i]) { // case 1
        int profit = prices[i] - buyprice;
        maxprofit = Math.max(maxprofit, profit);
      } else {
        buyprice = prices[i];
      } // case 2
    }
    return maxprofit;
  }

  // find index of key (simple code )
  public static void search(int nums[]) {
    for (int i = 0; i < nums.length; i++) {
      if (nums[i] == 0) {
        System.out.print("key index = " + i);
      } else {
        System.out.println();
      }
    }
  }

  // triplets
  public static void triplets(int nums[]) {
    int n = nums.length;

    for (int i = 0; i < n; i++) {
      int a = nums[i];
      for (int j = i + 1; j < n; j++) {
        int b = nums[j];
        for (int k = i + 2; k < n; k++) {
          int c = nums[k];
          if ((a + b + c) == 11) {
            System.out.println("[" + a + "," + b + "," + c + "]");
            {
              System.out.println();
            }
          }
        }
      }
    }

  }

  public static void main(String[] args) {

    int nums[] = { 7,1,5,4,9,0,8 };

    //System.out.println(buyAndsellprice(nums));
    triplets(nums);

  }

}
