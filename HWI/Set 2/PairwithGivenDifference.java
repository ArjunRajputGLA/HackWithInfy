import java.util.*;
public class PairwithGivenDifference {
    public static void main(String args[]){
        int[] arr = {1, 5, 3, 4, 2, 5, 7, 9, 2, 5, 2, 9, 5, 9, 2, 1, 4, 6, 3, 0, 1, 8};
        int k = 1;
        if(arr == null || arr.length == 0 || k<0){
            System.out.println(0);
            return;
        }
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for(int num: arr){
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        int count = 0;
        for(int x: freqMap.keySet()){
            if(k == 0){
                if(freqMap.get(x) > 1) count++;
            }
            else{
                if(freqMap.containsKey(x+k)) count++;
            }
        }
        System.out.println(count);
    }
} 