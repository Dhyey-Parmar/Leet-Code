class Solution {
    public int[] decompressRLElist(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<nums.length-1;){
            for(int j=0;j<nums[i];j++){
                arr.add(nums[i+1]);
            }
            i+=2;
        }
        return arr.stream().mapToInt(Integer::intValue).toArray();
        }
}