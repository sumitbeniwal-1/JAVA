// Maximum subarray sum using Prefix sum.
// Time complexity = O(n^2) because of two loops, better than brute force approach.

public class maxSubArraySumPrefix {
    public static void sumPrefix(int[] arr){
        int[] prefix = new int[arr.length];
        int max_sum = Integer.MIN_VALUE;
        int curr_sum = 0;
        prefix[0] = arr[0];
        // calculate prefix array
        for(int i = 1; i < arr.length; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        for(int i = 0; i < arr.length; i++){
            // int start = i;
            for(int j = i; j < arr.length; j++){
                // int end = j;
                // using ternary operator if start == 0 first condition will run otherwise second.
                // Formula for range is :- prefix[end] = prefix[end] - prefix[start-1]
                curr_sum = i == 0 ? prefix[j]: prefix[j] - prefix[i -1];

                if(max_sum < curr_sum){
                    max_sum = curr_sum;
                }
            }
        }
        System.out.println("The maximum sum is " + max_sum);
    }
    public static void main(String[] args){
        int[] arr = {2,4,6,8,10};
        sumPrefix(arr);
    }
}