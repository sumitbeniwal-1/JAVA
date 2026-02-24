public class reverseArray {
    public static void reverse(int[] arr) {
        int l = 0, r = arr.length-1;
        while(l < r){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++; r--;
        }
        for(int n: arr){
            System.out.print(n + " ");
        }
    }
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        reverse(arr);
    }
}
