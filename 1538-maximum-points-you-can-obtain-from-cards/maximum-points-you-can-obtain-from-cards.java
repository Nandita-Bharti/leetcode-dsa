class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length , score = 0 , ls = 0 , rs = 0;
        for(int i = 0; i <= k-1; i++){
            ls += cardPoints[i];
            score = ls;
        }
        int rightIdx = n-1;
        for(int i = k-1; i >= 0; i--){
            ls -= cardPoints[i];
            rs += cardPoints[rightIdx];
            score = Math.max(score , ls+rs);
            rightIdx--;
        }
        return score;
    }
}