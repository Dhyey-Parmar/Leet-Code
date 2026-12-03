class Solution {
    public int lengthOfLongestSubstring(String s) {
        int arr[]=new int[128];
        for(int i=0;i<128;i++){
            arr[i]=-1;
        }
        int j=0,maxlength=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(arr[ch]>=j){
                j=arr[ch]+1;
            }
            arr[ch]=i;
            int length=i-j+1;
            if(length>maxlength){
                maxlength=length;
            }

        }
        return maxlength;
    }
}