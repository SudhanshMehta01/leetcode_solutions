class Solution {
    public int maxVowels(String s, int k) {

        //brute force
        // int n = s.length();
        // char[]arr = s.toCharArray();
        // int maxCount = Integer.MIN_VALUE;
        // for(int i=0;i<=n-k;i++){
        //     int count=0;
        //     for(int j=i;j<i+k;j++){
        //         if(arr[j]=='a' || arr[j]=='e' || arr[j]=='i'||arr[j]=='o'||arr[j]=='u'){
        //         count++;
        //         }
        //     }
        //     maxCount = Math.max(maxCount,count);
        // }
        // return maxCount;


        int n = s.length();
        int count=0;
        for(int i=0;i<k;i++){
            if(isVowel(s.charAt(i))) count++;
        }
        int max = count;
        for(int i=k;i<n;i++){
            if(isVowel(s.charAt(i-k)))count--;
            if(isVowel(s.charAt(i)))count++;
            max = Math.max(max , count);
        }
        return max;
    }
    boolean isVowel(char ch){
        return ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u';
    }
}