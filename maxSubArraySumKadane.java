// Maximum subarray sum using Kadane's algorithm.
// Time complexity = O(n) because of single loop.

public class maxSubArraySumKadane {
    public static void sumKadane(int[] arr){
        int max_sum = Integer.MIN_VALUE;
        int curr_sum = 0;
        for(int i = 0; i < arr.length; i++){
            curr_sum += arr[i];
            // In Kadane's algorithm if the current sum is negative replace it with a zero.
            if(curr_sum < 0){
                curr_sum = 0;
            }
            max_sum = Math.max(curr_sum,max_sum);
        }
        System.out.println("Maximum sum is " + max_sum);
    }
    public static void main(String[] args){
        int[] arr = {2,4,6,8,10};
        sumKadane(arr);
    }
}