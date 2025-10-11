package pradeepshah.SpringProject.demo.DSA.twoPointer;

import java.util.Arrays;

/**
 * Problem:
 * Find 3 numbers whose sum is closest to target.
 *
 * Input: [-1, 2, 1, -4], target = 1
 * Output: 2 (-1 + 2 + 1)
 */
public class sumClosest {



   static int minClosestSum(int[] arr, int target){
       Arrays.sort(arr);
       int n = arr.length;
       int minSum = Integer.MAX_VALUE;
       for(int i = 0;i<n;i++){
           int j = i+1,k = n-1;
           while (j < k){
               int temp = arr[i] + arr[j] + arr[k];
               if(minSum == Integer.MAX_VALUE){
                   minSum = temp;
               }
               if(temp == target){
                   return temp;
               }
               if(Math.abs(target-temp) < Math.abs(target - minSum)){
                   minSum = temp;
               }
               if(temp < target){
                   j++;
               }else{
                   k--;
               }
           }
       }
       return minSum;
    }

    public static void main(String[] agrs){
       int[] arr = {-1, 2, 1, -4};
       int target = 1;
        System.out.println("min sum " + minClosestSum(arr, target));

    }
}
