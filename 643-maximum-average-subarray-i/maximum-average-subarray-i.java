class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int n = arr.length;
        double avg =0;
        for(int i=0;i<k;i++){
            avg += arr[i];
        }
        double maxAvg = avg;
        for(int i=k;i<n;i++){
            avg = avg - arr[i-k] +arr[i];
            maxAvg = (double)Math.max(maxAvg,avg);
        }
        return maxAvg/k;
    }
}