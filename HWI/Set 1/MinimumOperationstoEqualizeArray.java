public class MinimumOperationstoEqualizeArray {
    public static void main(String args[]){
        int arr[] = {1, 2, 3, 4, 5};
        if(arr == null || arr.length == 0){
            System.out.println(0);
            return;
        }
        int min = arr[0];
        for(int num: arr){
            if(num < min) min = num;
        }

        int moves = 0;
        for(int num: arr){
            moves += (num-min);
        }
        System.out.println(moves);
    }
} 