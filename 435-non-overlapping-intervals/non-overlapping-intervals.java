class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals , (a,b) ->
            Integer.compare(a[1],b[1])
        );
        int prevEnd = intervals[0][1];
        int cnt = 0 , n = intervals.length;
        for(int i = 1; i < n; i++){
            if(intervals[i][0] < prevEnd){
                cnt++;
            }
            else{ 
                prevEnd = intervals[i][1];
            }
        }
    return cnt;
    }
}