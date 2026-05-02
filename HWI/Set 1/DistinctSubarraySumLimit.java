import java.util.HashMap;

public class DistinctSubarraySumLimit {
    public static void main(String[] args) {
        int arr[] = {3, 1, 2, 1, 2, 3, 4, 9, 5, 3, 4, 6};
        int k = 2;
        if (arr == null || arr.length == 0 || k <= 0) {
            System.out.println(0);
            return;
        }
        int n = arr.length;
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int left = 0;

        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for(int right = 0; right < n; right++){
            freqMap.put(arr[right], freqMap.getOrDefault(arr[right], 0) + 1);
            currSum += arr[right];

            while(freqMap.size() > k){
                currSum -= arr[left];
                freqMap.put(arr[left], freqMap.get(arr[left]) - 1);
                if(freqMap.get(arr[left]) == 0) freqMap.remove(arr[left]);
                left++;
            }
            maxSum = Math.max(maxSum, currSum);
        }
        System.out.println(maxSum);
    }
} 