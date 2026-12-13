// class Solution {
//     public int singleNonDuplicate(int[] nums) {
//         int n = nums.length;
//         int ans =0;
//         for(int i =0;i<n;i++){
//             ans ^= nums[i];
//         }
//         return ans;
        
//     }
// }
class Solution {
    public int singleNonDuplicate(int[] arr) {
        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            int mid = i + (j - i) / 2;

            if (mid % 2 != 0) {
                mid--;
            }

            if (arr[mid] == arr[mid + 1]) {
                i = mid + 2;
            }
            else {
                j = mid;
            }
        }
        return arr[i];
    }
}