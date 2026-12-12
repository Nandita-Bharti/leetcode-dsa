class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length , i = 1 , peak = 1 , down = 1;
        int sum = 1;
        while(i < n){
            if(i < n && ratings[i] == ratings[i-1]){
                sum++;
                i++;
                continue;
            }
            peak = 1;
            while(i < n && ratings[i] > ratings[i-1]){
                peak++;
                sum += peak;
                i++;
            }
            down = 1;
            while(i < n && ratings[i] < ratings[i-1]){
                sum += down;
                down++;
                i++;
            }
            if(down > peak){
                sum = sum+(down-peak);
            }
        }
        return sum;
    }
}