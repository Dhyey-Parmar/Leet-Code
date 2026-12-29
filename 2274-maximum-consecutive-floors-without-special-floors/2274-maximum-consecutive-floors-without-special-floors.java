class Solution {
    public int maxConsecutive(int bottom, int top, int[] special) {
        int count=0;
        Arrays.sort(special);
        for(int i=1;i<special.length;i++){
            count=Math.max(count,special[i]-special[i-1]-1);
        }
        count=Math.max(count,special[0]-bottom);
        count=Math.max(count,top-special[special.length-1]);
        return count;
    }
}