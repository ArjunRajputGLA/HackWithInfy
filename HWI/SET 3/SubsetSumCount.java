public class SubsetSumCount{
    public static void main(String args[]){
        int nums[] = {3, 5, 6, 2, 1, 4, 1, 7, 2};
        int target = 5;
        int dp[] = new int[target+1];
        dp[0] = 1;
        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                dp[j] += dp[j-num];
            }
        }
        System.out.println(dp[target]);
    }
} 