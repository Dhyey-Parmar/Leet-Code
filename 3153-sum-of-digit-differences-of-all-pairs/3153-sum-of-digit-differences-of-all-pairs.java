class Solution {
    public long sumDigitDifferences(int[] nums) {
        int n = nums.length;
        long ans = 0;

        int[][] freq = new int[10][10];

        for (int num : nums) {
            int pos = 0;

            while (num > 0) {
                int digit = num % 10;
                freq[pos][digit]++;
                num /= 10;
                pos++;
            }
        }

        for (int pos = 0; pos < 10; pos++) {
            for (int digit = 0; digit < 10; digit++) {
                long count = freq[pos][digit];
                ans += count * (n - count);
            }
        }

        return ans / 2;
    }
}