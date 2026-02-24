// Maximum subarray sum using Brute force algorithm.
// Time complexity = O(n^3) because of three loops

public class maxSubArraySumBrute {
    public static void sumBrute(int[] arr){
        int max_sum = Integer.MIN_VALUE;                  //for counting total subArrays
        int curr_sum = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                curr_sum = 0;
                for(int k = i; k <= j; k++) {             // start = i , end = j
                    curr_sum += arr[k];                   // subArray sum
                }
                System.out.println(curr_sum);
                if (max_sum < curr_sum) {
                    max_sum = curr_sum;
                }
            }
            System.out.println();
        }
        System.out.println("\nMaximum sum = " + max_sum);
    }
    public static void main(String[] args){
        int[] arr = {2,4,6,8,10};
        sumBrute(arr);
    }
}

