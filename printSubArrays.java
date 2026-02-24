public class printSubArrays {
    public static void subArrays(int[] arr){
        int t = 0;                                        //for counting total subArrays
        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                for(int k = i; k <= j; k++) {             // start = i , end = j
                    System.out.print(arr[k] + " ");       // subArray
                }
                t++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subArrays are: " + t);
    }
    public static void main(String[] args){
        int[] arr = {2,4,6,8,10};
        subArrays(arr);
    }
}
