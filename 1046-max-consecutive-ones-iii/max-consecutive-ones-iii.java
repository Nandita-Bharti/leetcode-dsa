class Solution {
    public int longestOnes(int[] nums, int k) {
        //Optimal - o(n)
        int n = nums.length;
        int maxLen = 0 , zeros = 0 , l = 0 , r = 0;
        while(r < n){
            if(nums[r] == 0) zeros++;
            if(zeros <= k){
                maxLen = Math.max(maxLen , r-l+1);
            }
            if(zeros > k){
                if(nums[l] == 0) zeros--;
                l++;
            }
            r++;
        }
        return maxLen;
    }
    
}