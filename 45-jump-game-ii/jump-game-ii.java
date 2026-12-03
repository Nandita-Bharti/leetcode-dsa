class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int l = 0 , r = 0 , cnt = 0;
        while(r < n-1){
            int lastJump = Integer.MIN_VALUE;
            for(int i = l; i <= r; i++){
                lastJump = Math.max(lastJump , i+nums[i]);
            }
            l = r+1;
            r = lastJump;
            cnt++;
        }
        return cnt;
    }
}