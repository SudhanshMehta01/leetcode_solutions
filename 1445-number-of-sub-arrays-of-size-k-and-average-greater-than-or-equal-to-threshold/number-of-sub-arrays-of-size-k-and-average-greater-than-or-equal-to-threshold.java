class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int avg = 0;
        int count=0;
        for(int i=0;i<k;i++){
            avg += arr[i];
            
        }
        if(avg/k>=threshold)count++;
        for(int i=k;i<n;i++){
            avg = avg - arr[i-k] + arr[i];
            if(avg/k>=threshold)count++;
        }
        return count;
    }
}