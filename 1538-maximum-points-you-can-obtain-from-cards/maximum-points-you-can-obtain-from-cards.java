class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int totalSum =0;
        for(int i=0;i<n;i++) totalSum += cardPoints[i];
        if(k==n) return totalSum;
        int size = n-k;
        int sum=0;
        for(int i=0;i<size;i++){
            sum+= cardPoints[i];
        }
        int minSum = sum;
        for(int i=size;i<n;i++){
            sum = sum - cardPoints[i-size] + cardPoints[i];
            minSum = Math.min(minSum,sum);
        }
        return totalSum - minSum;
    }
}