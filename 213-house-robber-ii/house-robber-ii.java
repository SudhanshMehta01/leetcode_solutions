class Solution {
    public int rob(int[] arr) {
        int n = arr.length;
        if(n==1) return arr[0];
        int first = solve(arr,0,n-2);
        int second= solve(arr,1,n-1);
        return Math.max(first,second);

    }
    public int solve(int[]arr ,int start,int end){
        int [] dp = new int[arr.length];
        if(start==end) return arr[start];
        dp[start] = arr[start];
        dp[start+1]= Math.max(arr[start],arr[start+1]);
        for(int i=start+2;i<=end;i++){
            dp[i] = Math.max(dp[i-1],arr[i]+dp[i-2]);
        }
        return dp[end];
    }
}