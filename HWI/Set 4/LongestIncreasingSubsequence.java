public class LongestIncreasingSubsequence {
    public static void main(String args[]){
        int nums[] = {10, 9, 2, 5, 3, 7, 101, 18};
        LongestIncreasingSubsequence solution = new LongestIncreasingSubsequence();
        System.out.println(solution.lengthOfLIS(nums));
    }

    public int lengthOfLIS(int[] nums) {
        return fun(nums, 0, -1);
    }

    public int fun(int[] nums, int i, int p){
        if(i == nums.length) return 0;
        int max = 0;
        if(p == -1 || nums[i] > nums[p]) max = 1 + fun(nums, i+1, i);
        max = Math.max(max, fun(nums, i+1, p));
        return max;
    }
} 