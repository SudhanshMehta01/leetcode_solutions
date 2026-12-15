class Solution {
    public int deleteAndEarn(int[] arr) {

        // 1. Find maximum element
        int n = arr.length;
        int max=0;
        for(int i=0;i<n;i++){
            max = Math.max(max,arr[i]);
        }

        // 2. Create points array
        int[] points = new int[max+1];

        // 3. Store total points for each value
        for(int i=0;i<n;i++){
            points[arr[i]] += arr[i];
        }

        // 4. Create dp array
        int[] dp = new int[max+1];

        // 5. Initialize base cases
        if(n<=1) return arr[0];
        dp[0] = points[0];
        dp[1] = points[1];

        // 6. Apply House Robber recurrence
        for(int i=2;i<points.length;i++){
            dp[i] = Math.max(dp[i-1],points[i]+dp[i-2]);
        }


        // 7. Return answer
        return dp[points.length-1];
    }
}