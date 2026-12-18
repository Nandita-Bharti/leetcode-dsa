        //Brute - 0(n^2)
        // int n = nums.length;
        // int maxLen = 0;
        // for(int i = 0; i < n; i++){
        //     int zeros = 0;
        //     for(int j = i; j < n; j++){
        //         if(nums[j] == 0) zeros++;
        //         if(zeros <= k){
        //             maxLen = Math.max(maxLen , j-i+1);
        //         }
        //     }
        // }
        // return maxLen;
class Solution {
    public int longestOnes(int[] nums, int k) {
        //Better - 0(2*n)
        int n = nums.length;
        int maxLen = 0 , zeros = 0 , l = 0 , r = 0;
        while(r < n){
            if(nums[r] == 0) zeros++;
            if(zeros <= k){
                maxLen = Math.max(maxLen , r-l+1);
            }
            while(zeros > k){
                if(nums[l] == 0) zeros--;
                l++;
            }
            r++;
        }
        return maxLen;
    }
}