public class MaximumConsecutiveOnesAfterOneFlip {
    public static void main(String args[]){
        int nums[] = {1,0,1,1,1,1,0,1,1,1,0,1};
        int n = nums.length;
        int left = 0;
        int zeroCount = 0;
        int maxLen = Integer.MIN_VALUE;

        for(int right = 0; right<n; right++){
            if(nums[right] == 0) zeroCount++;
            while(zeroCount > 1){
                if(nums[left] == 0) zeroCount--;
                left++;
            }
            maxLen = Math.max(maxLen, right-left+1);
        }        
        System.out.println(maxLen);
    }    
} 