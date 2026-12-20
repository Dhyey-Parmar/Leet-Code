class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
            if(min>nums[i]){
                    min=nums[i];
                }
                if(max<nums[i]){
                    max=nums[i];
                }
            for(int j=i;j<nums.length;j++){
                if(min>nums[j]){
                    min=nums[j];
                }
                if(max<nums[j]){
                    max=nums[j];
                }
                sum+=(long)(max-min);
            }
        }
        return sum;
    }
}