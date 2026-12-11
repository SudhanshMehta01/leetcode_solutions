class Solution {
    public long maximumSubarraySum(int[] arr, int k) {
        int n = arr.length;
        long sum = 0;
        long maxSum =0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<k;i++){
            sum+=arr[i];
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        if(map.size()==k) maxSum = sum;

        for(int i=k;i<n;i++){
            sum = sum - arr[i-k] +arr[i];
            map.put(arr[i-k],map.getOrDefault(arr[i-k],0)-1);
            if(map.get(arr[i-k])==0) map.remove(arr[i-k]);
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
            if(map.size()==k) maxSum = Math.max(maxSum,sum);
        }
        return maxSum;
    }
}