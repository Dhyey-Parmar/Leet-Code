class Solution {
    public long maxProduct(int[] nums) {
        long max = Integer.MIN_VALUE;
        long secondMax = Integer.MIN_VALUE;

        for(int i=0 ; i<nums.length ; i++){
            long num = Math.abs((long)nums[i]);

            if(num>max){
                secondMax = max;
                max = num;
            }
            else if(num>secondMax){
                secondMax = num;
            }
        }

        return max*secondMax*100000;
    }
}