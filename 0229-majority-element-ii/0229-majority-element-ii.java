class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Arrays.sort(nums);
       List<Integer> list = new ArrayList<>();
       int count=1;
       for(int i=1;i<nums.length;i++){
        if(nums[i-1]==nums[i]){
            count++;
        }else{
            if(count>(nums.length/3)){
                list.add(nums[i-1]);
            }
            count=1;
        }
       } 
       if(count>(nums.length/3)){
            list.add(nums[nums.length-1]);
            return list;
        }
        return list;
    }
}