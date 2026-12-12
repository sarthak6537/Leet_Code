class Solution {
    public int longestOnes(int[] nums, int k) {

        int n = nums.length;
        int i = 0;          
        int zeroes = 0;
        int maxlen = 0;


        for (int j = 0; j < n; j++) {   // right pointer

            if (nums[j] == 0) {
                zeroes++;
            }

            while (zeroes > k) {
                if (nums[i] == 0) {
                    zeroes--;
                }
                i++;
            }

            maxlen = Math.max(maxlen, j - i + 1);
        }

        return maxlen;
    }
}